import java.util.Scanner;

/**
 * MAIN MENU (Student 3 - Faiza Batool)
 * Console interface for the whole Hospital Emergency & OPD Management System.
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final HospitalSystem hospital = new HospitalSystem();

    public static void main(String[] args) {
        System.out.println("=====================================================");
        System.out.println("   HOSPITAL EMERGENCY & OPD MANAGEMENT SYSTEM");
        System.out.println("=====================================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ", 0, 14);
            System.out.println();
            switch (choice) {
                case 1  -> registerPatient();
                case 2  -> searchPatient();
                case 3  -> addHistoryNote();
                case 4  -> addPrescription();
                case 5  -> deletePatient();
                case 6  -> showAllPatients();
                case 7  -> issueToken();
                case 8  -> callNextToken();
                case 9  -> hospital.showOpdQueue();
                case 10 -> System.out.println(hospital.undoLastPrescription());
                case 11 -> registerEmergency();
                case 12 -> treatNextEmergency();
                case 13 -> hospital.showEmergencyQueue();
                case 14 -> hospital.printDashboard();
                case 0  -> running = false;
            }
            System.out.println();
        }
        System.out.println("Thank you. System closed.");
        sc.close();
    }

    private static void printMenu() {
        System.out.println("---------------- MAIN MENU ----------------");
        System.out.println(" 1. Register new patient          (BST)");
        System.out.println(" 2. Search patient by ID          (BST)");
        System.out.println(" 3. Add medical history note      (BST)");
        System.out.println(" 4. Add prescription              (BST + Stack)");
        System.out.println(" 5. Delete patient                (BST)");
        System.out.println(" 6. Show all patients, sorted     (BST in-order)");
        System.out.println(" 7. Issue OPD token               (Queue)");
        System.out.println(" 8. Call next OPD patient         (Queue)");
        System.out.println(" 9. Show OPD queue                (Queue)");
        System.out.println("10. Undo last prescription        (Stack)");
        System.out.println("11. Register emergency case       (Priority Queue)");
        System.out.println("12. Treat next emergency          (Priority Queue)");
        System.out.println("13. Show emergency queue          (Priority Queue)");
        System.out.println("14. Hospital dashboard");
        System.out.println(" 0. Exit");
        System.out.println("-------------------------------------------");
    }

    // ---------- Patient menu actions ----------

    private static void registerPatient() {
        String name = readText("Patient name: ");
        int age = readInt("Age (1-120): ", 1, 120);
        Patient p = hospital.registerPatient(name, age);
        System.out.println("Patient registered successfully. Assigned ID: " + p.getId());
    }

    private static void searchPatient() {
        int id = readInt("Patient ID: ", 1, Integer.MAX_VALUE);
        Patient p = hospital.findPatient(id);
        if (p == null) {
            System.out.println("No patient found with ID " + id + ".");
            return;
        }
        System.out.println(p);
        printHistory(p);
    }

    /** Asks for an ID and confirms the patient exists BEFORE asking for anything else. */
    private static Patient askForRegisteredPatient() {
        int id = readInt("Patient ID (0 to cancel): ", 0, Integer.MAX_VALUE);
        if (id == 0) {
            return null;
        }
        Patient p = hospital.findPatient(id);
        if (p == null) {
            System.out.println("No patient found with ID " + id + ". Use option 6 to see all IDs.");
            return null;
        }
        System.out.println("Patient found: " + p.getName() + " (ID " + p.getId() + ")");
        return p;
    }

    private static void addHistoryNote() {
        Patient p = askForRegisteredPatient();
        if (p == null) {
            return;
        }
        String note = readText("Medical note (diagnosis / observation): ");
        hospital.addHistoryNote(p.getId(), note);
        System.out.println("Medical history updated.");
    }

    private static void addPrescription() {
        Patient p = askForRegisteredPatient();
        if (p == null) {
            return;
        }
        String medicine = readText("Medicine name: ");
        String dosage = readText("Dosage (e.g. 500mg twice daily): ");
        hospital.addPrescription(p.getId(), medicine, dosage);
        System.out.println("Prescription saved. You can undo it from menu option 10.");
    }

    private static void deletePatient() {
        int id = readInt("Patient ID to delete: ", 1, Integer.MAX_VALUE);
        if (hospital.deletePatient(id)) {
            System.out.println("Patient " + id + " deleted.");
        } else {
            System.out.println("No patient found with ID " + id + ".");
        }
    }

    private static void showAllPatients() {
        var list = hospital.allPatientsSorted();
        if (list.isEmpty()) {
            System.out.println("No patients registered yet.");
            return;
        }
        System.out.println("All patients (sorted by ID):");
        for (Patient p : list) {
            System.out.println("  " + p);
        }
    }

    // ---------- OPD queue actions ----------

    private static void issueToken() {
        int id = readInt("Patient ID: ", 1, Integer.MAX_VALUE);
        OpdQueue.Token t = hospital.issueOpdToken(id);
        if (t == null) {
            System.out.println("No patient found with ID " + id + ". Register the patient first.");
        } else {
            System.out.println("Token issued: " + t);
        }
    }

    private static void callNextToken() {
        OpdQueue.Token t = hospital.callNextOpdPatient();
        if (t == null) {
            System.out.println("No patients waiting in OPD.");
        } else {
            System.out.println("Now calling -> " + t);
        }
    }

    // ---------- Emergency actions ----------

    private static void registerEmergency() {
        String name = readText("Patient name: ");
        String condition = readText("Condition (e.g. chest pain): ");
        int severity = readInt("Severity (1 = mild ... 10 = critical): ", 1, 10);
        var c = hospital.registerEmergency(name, condition, severity);
        System.out.println("Emergency registered: " + c);
    }

    private static void treatNextEmergency() {
        var c = hospital.treatNextEmergency();
        if (c == null) {
            System.out.println("No emergency cases waiting.");
        } else {
            System.out.println("TREAT NOW -> " + c);
        }
    }

    // ---------- Helpers ----------

    private static void printHistory(Patient p) {
        if (p.getMedicalHistory().isEmpty()) {
            System.out.println("  (no medical history yet)");
            return;
        }
        System.out.println("  Medical history:");
        for (String entry : p.getMedicalHistory()) {
            System.out.println("    - " + entry);
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // fall through and ask again
            }
            System.out.println("Please enter a whole number from " + min + " to " + max + ".");
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = sc.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("This field cannot be empty.");
        }
    }
}
