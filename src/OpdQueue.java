/**
 * MODULE 2a (Student 2 - Amna Shaukat)
 * FIFO queue of OPD tokens, built with a linked list.
 * First patient who gets a token is the first one called.
 */
public class OpdQueue {

    /** A token given to one patient. */
    public static class Token {
        private final int tokenNo;
        private final int patientId;
        private final String patientName;

        Token(int tokenNo, int patientId, String patientName) {
            this.tokenNo = tokenNo;
            this.patientId = patientId;
            this.patientName = patientName;
        }

        public int getTokenNo()       { return tokenNo; }
        public int getPatientId()     { return patientId; }
        public String getPatientName() { return patientName; }

        @Override
        public String toString() {
            return String.format("Token #%-4d | ID %-6d | %s", tokenNo, patientId, patientName);
        }
    }

    /** One link in the chain. */
    private static class Node {
        Token token;
        Node next;

        Node(Token token) {
            this.token = token;
        }
    }

    private Node front;   // next patient to be called
    private Node rear;    // last patient who got a token
    private int size = 0;
    private int nextTokenNo = 1;

    /** Adds a new token at the rear of the queue. */
    public Token issueToken(int patientId, String patientName) {
        Token token = new Token(nextTokenNo++, patientId, patientName);
        Node node = new Node(token);
        if (rear == null) {
            front = node;
            rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
        size++;
        return token;
    }

    /** Removes and returns the token at the front (null if empty). */
    public Token callNext() {
        if (front == null) {
            return null;
        }
        Token token = front.token;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return token;
    }

    /** Returns the front token without removing it (null if empty). */
    public Token peek() {
        return front == null ? null : front.token;
    }

    public int size() {
        return size;
    }

    /** Prints the queue from front to rear. */
    public void display() {
        if (size == 0) {
            System.out.println("OPD queue is empty.");
            return;
        }
        System.out.println("OPD queue (front -> rear):");
        for (Node n = front; n != null; n = n.next) {
            System.out.println("  " + n.token);
        }
    }
}
