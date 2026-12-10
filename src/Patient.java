import java.util.ArrayList;
import java.util.List;

/**
 * A patient record.
 * Stored inside the BST (PatientBST) and keyed by the patient ID.
 */
public class Patient {

    private final int id;
    private final String name;
    private final int age;
    private final List<String> medicalHistory = new ArrayList<>();

    public Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId()                       { return id; }
    public String getName()                  { return name; }
    public int getAge()                      { return age; }
    public List<String> getMedicalHistory()  { return medicalHistory; }

    /** Adds one entry (diagnosis, note, prescription...) to the history. */
    public void addHistory(String entry) {
        medicalHistory.add(entry);
    }

    /** Removes the most recent copy of an entry. Used by the Undo feature. */
    public boolean removeLastHistory(String entry) {
        int index = medicalHistory.lastIndexOf(entry);
        if (index < 0) {
            return false;
        }
        medicalHistory.remove(index);
        return true;
    }

    @Override
    public String toString() {
        return String.format("ID: %-6d | Name: %-20s | Age: %-3d | History entries: %d",
                id, name, age, medicalHistory.size());
    }
}
