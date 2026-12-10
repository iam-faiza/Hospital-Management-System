import java.util.List;

/**
 * INTEGRATION LAYER (Student 3 - Faiza Batool)
 * Connects the three data-structure modules into one hospital system:
 *   - PatientBST          -> patient records      (Student 1)
 *   - OpdQueue            -> OPD token line       (Student 2)
 *   - PrescriptionStack   -> undo of prescriptions (Student 2)
 *   - EmergencyHeap       -> emergency triage     (Student 3)
 */
public class HospitalSystem {

    private final PatientBST patients = new PatientBST();
    private final OpdQueue opdQueue = new OpdQueue();
    private final PrescriptionStack rxStack = new PrescriptionStack();
    private final EmergencyHeap emergencies = new EmergencyHeap();

    private static final int FIRST_PATIENT_ID = 1001;

    // ================= PATIENT RECORDS (BST) =================

    public Patient registerPatient(String name, int age) {
        Patient p = new Patient(nextFreeId(), name, age);
        patients.insert(p);
        return p;
    }

    /**
     * Returns the lowest ID (starting at 1001) that no current patient uses.
     * IDs freed by a deletion are reused, so after deleting 1001 the next patient gets 1001.
     * The in-order list is sorted, so one scan finds the first gap.
     */
    private int nextFreeId() {
        int candidate = FIRST_PATIENT_ID;
        for (Patient p : patients.inOrder()) {
            if (p.getId() == candidate) {
                candidate++;
            } else if (p.getId() > candidate) {
                break;
            }
        }
        return candidate;
    }

    public Patient findPatient(int id) {
        return patients.search(id);
    }

    public boolean addHistoryNote(int id, String note) {
        return patients.addMedicalHistory(id, note);
    }

    /** Writes a prescription into the patient's history AND pushes it on the undo stack. */
    public boolean addPrescription(int id, String medicine, String dosage) {
        Patient p = patients.search(id);
        if (p == null) {
            return false;
        }
        String entry = "Rx: " + medicine + " (" + dosage + ")";
        p.addHistory(entry);
        rxStack.push(new Prescription(id, entry));
        return true;
    }

    /** Deletes the patient and drops their prescriptions from the undo stack,
     *  so a reused ID can never undo someone else's prescription. */
    public boolean deletePatient(int id) {
        boolean removed = patients.delete(id);
        if (removed) {
            rxStack.removeForPatient(id);
        }
        return removed;
    }

    public List<Patient> allPatientsSorted() {
        return patients.inOrder();
    }

    public int patientCount() {
        return patients.size();
    }

    // ================= OPD TOKENS (QUEUE) =================

    public OpdQueue.Token issueOpdToken(int id) {
        Patient p = patients.search(id);
        if (p == null) {
            return null;
        }
        return opdQueue.issueToken(p.getId(), p.getName());
    }

    public OpdQueue.Token callNextOpdPatient() {
        return opdQueue.callNext();
    }

    public void showOpdQueue() {
        opdQueue.display();
    }

    // ================= UNDO (STACK) =================

    /** Takes back the most recent prescription. Returns a message for the user. */
    public String undoLastPrescription() {
        Prescription rx = rxStack.pop();
        if (rx == null) {
            return "Nothing to undo. No prescriptions recorded.";
        }
        Patient p = patients.search(rx.getPatientId());
        if (p == null) {
            return "Patient of that prescription was deleted. Entry dropped from undo history.";
        }
        p.removeLastHistory(rx.getEntry());
        return "Undone: '" + rx.getEntry() + "' removed from " + p.getName() + " (ID " + p.getId() + ").";
    }

    // ================= EMERGENCY TRIAGE (PRIORITY QUEUE) =================

    public EmergencyHeap.EmergencyCase registerEmergency(String name, String condition, int severity) {
        return emergencies.add(name, condition, severity);
    }

    public EmergencyHeap.EmergencyCase treatNextEmergency() {
        return emergencies.treatNext();
    }

    public void showEmergencyQueue() {
        emergencies.display();
    }

    // ================= DASHBOARD =================

    public void printDashboard() {
        System.out.println("\n================ HOSPITAL DASHBOARD ================");
        System.out.println("Registered patients       : " + patients.size());
        System.out.println("Patients waiting in OPD   : " + opdQueue.size());
        System.out.println("Emergency cases waiting   : " + emergencies.size());

        OpdQueue.Token nextToken = opdQueue.peek();
        System.out.println("Next OPD token            : " + (nextToken == null ? "None" : nextToken));

        EmergencyHeap.EmergencyCase nextCase = emergencies.peek();
        System.out.println("Next emergency to treat   : " + (nextCase == null ? "None" : nextCase));

        System.out.println("Undo history (newest first, max " + PrescriptionStack.CAPACITY + "):");
        rxStack.display();
        System.out.println("====================================================\n");
    }
}
