/**
 * MODULE 2b (Student 2 - Amna Shaukat)
 * Stack (LIFO) that keeps only the LAST 5 prescriptions.
 * Used by "Undo Last Entry". When the stack is full, the oldest
 * prescription at the bottom is dropped to make room.
 */
public class PrescriptionStack {

    public static final int CAPACITY = 5;

    private final Prescription[] items = new Prescription[CAPACITY];
    private int top = -1;   // index of the newest item, -1 when empty

    /** Pushes a prescription. If the stack is full, the oldest one is removed. */
    public void push(Prescription prescription) {
        if (top == CAPACITY - 1) {
            // shift everything down by one, losing the oldest entry at index 0
            for (int i = 0; i < CAPACITY - 1; i++) {
                items[i] = items[i + 1];
            }
            top--;
        }
        items[++top] = prescription;
    }

    /** Removes and returns the newest prescription (null if empty). */
    public Prescription pop() {
        if (isEmpty()) {
            return null;
        }
        Prescription p = items[top];
        items[top] = null;
        top--;
        return p;
    }

    /** Removes every stored prescription that belongs to this patient (used on delete). */
    public void removeForPatient(int patientId) {
        int write = 0;
        for (int read = 0; read <= top; read++) {
            if (items[read].getPatientId() != patientId) {
                items[write++] = items[read];
            }
        }
        for (int i = write; i <= top; i++) {
            items[i] = null;
        }
        top = write - 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }

    /** Prints the stored prescriptions, newest first. */
    public void display() {
        if (isEmpty()) {
            System.out.println("  (no prescriptions stored)");
            return;
        }
        for (int i = top; i >= 0; i--) {
            System.out.println("  " + items[i]);
        }
    }
}
