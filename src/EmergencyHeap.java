import java.util.Arrays;
import java.util.Comparator;

/**
 * MODULE 3 (Student 3 - Faiza Batool)
 * Priority Queue implemented as a MAX-HEAP (array based).
 *
 * Priority rule:
 *   1. Higher severity (10 = most critical) is treated first.
 *   2. Same severity -> the patient who arrived earlier is treated first.
 */
public class EmergencyHeap {

    /** One emergency case. */
    public static class EmergencyCase {
        private final int caseNo;
        private final String patientName;
        private final String condition;
        private final int severity;       // 1 (mild) .. 10 (critical)
        private final long arrivalOrder;  // used to break ties

        EmergencyCase(int caseNo, String patientName, String condition, int severity, long arrivalOrder) {
            this.caseNo = caseNo;
            this.patientName = patientName;
            this.condition = condition;
            this.severity = severity;
            this.arrivalOrder = arrivalOrder;
        }

        public int getCaseNo()        { return caseNo; }
        public String getPatientName() { return patientName; }
        public String getCondition()  { return condition; }
        public int getSeverity()      { return severity; }
        public long getArrivalOrder() { return arrivalOrder; }

        @Override
        public String toString() {
            return String.format("Case #%-3d | Severity %2d/10 | %-18s | %s",
                    caseNo, severity, patientName, condition);
        }
    }

    private EmergencyCase[] heap = new EmergencyCase[16];
    private int size = 0;
    private int caseCounter = 0;
    private long arrivalCounter = 0;

    /** Returns true if case a must be treated before case b. */
    private static boolean hasHigherPriority(EmergencyCase a, EmergencyCase b) {
        if (a.severity != b.severity) {
            return a.severity > b.severity;
        }
        return a.arrivalOrder < b.arrivalOrder;
    }

    /** Adds a new emergency case into the heap. */
    public EmergencyCase add(String patientName, String condition, int severity) {
        caseCounter++;
        EmergencyCase c = new EmergencyCase(caseCounter, patientName, condition, severity, ++arrivalCounter);
        if (size == heap.length) {
            heap = Arrays.copyOf(heap, size * 2);
        }
        heap[size++] = c;
        siftUp(size - 1);
        return c;
    }

    /** Removes and returns the most urgent case (null if none). */
    public EmergencyCase treatNext() {
        if (size == 0) {
            return null;
        }
        EmergencyCase top = heap[0];
        heap[0] = heap[size - 1];
        heap[size - 1] = null;
        size--;
        siftDown(0);
        return top;
    }

    /** Returns the most urgent case without removing it. */
    public EmergencyCase peek() {
        return size == 0 ? null : heap[0];
    }

    public int size() {
        return size;
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (!hasHigherPriority(heap[index], heap[parent])) {
                break;
            }
            swap(index, parent);
            index = parent;
        }
    }

    private void siftDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = left + 1;
            int best = index;
            if (left < size && hasHigherPriority(heap[left], heap[best])) {
                best = left;
            }
            if (right < size && hasHigherPriority(heap[right], heap[best])) {
                best = right;
            }
            if (best == index) {
                break;
            }
            swap(index, best);
            index = best;
        }
    }

    private void swap(int i, int j) {
        EmergencyCase temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    /** Prints all waiting cases in the order they will be treated. */
    public void display() {
        if (size == 0) {
            System.out.println("No emergency cases waiting.");
            return;
        }
        EmergencyCase[] copy = Arrays.copyOf(heap, size);
        Arrays.sort(copy, Comparator
                .comparingInt(EmergencyCase::getSeverity).reversed()
                .thenComparingLong(EmergencyCase::getArrivalOrder));
        System.out.println("Emergency queue (treated top to bottom):");
        for (EmergencyCase c : copy) {
            System.out.println("  " + c);
        }
    }
}
