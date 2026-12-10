/**
 * One prescription that was written for a patient.
 * Stored on the undo stack so it can be taken back.
 */
public class Prescription {

    private final int patientId;
    private final String entry;   // the exact text added to the patient's history

    public Prescription(int patientId, String entry) {
        this.patientId = patientId;
        this.entry = entry;
    }

    public int getPatientId() { return patientId; }
    public String getEntry()  { return entry; }

    @Override
    public String toString() {
        return "Patient ID " + patientId + " -> " + entry;
    }
}
