import java.util.ArrayList;
import java.util.List;

/**
 * MODULE 1 (Student 1 - Fizza Waseem)
 * Binary Search Tree of patient records, keyed by Patient ID.
 *
 * Operations: insert, search, update medical history, delete, in-order sorted display.
 */
public class PatientBST {

    /** One node of the tree. */
    private static class Node {
        Patient patient;
        Node left;
        Node right;

        Node(Patient patient) {
            this.patient = patient;
        }
    }

    private Node root;
    private int size = 0;

    public int size() {
        return size;
    }

    // ---------------- INSERT ----------------

    /** Inserts a patient. Returns false if the ID already exists. */
    public boolean insert(Patient patient) {
        if (search(patient.getId()) != null) {
            return false;
        }
        root = insertRec(root, patient);
        size++;
        return true;
    }

    private Node insertRec(Node node, Patient patient) {
        if (node == null) {
            return new Node(patient);
        }
        if (patient.getId() < node.patient.getId()) {
            node.left = insertRec(node.left, patient);
        } else {
            node.right = insertRec(node.right, patient);
        }
        return node;
    }

    // ---------------- SEARCH ----------------

    /** Returns the patient with this ID, or null if not found. */
    public Patient search(int id) {
        Node current = root;
        while (current != null) {
            if (id == current.patient.getId()) {
                return current.patient;
            }
            current = (id < current.patient.getId()) ? current.left : current.right;
        }
        return null;
    }

    // ---------------- UPDATE MEDICAL HISTORY ----------------

    /** Adds a new entry to a patient's medical history. */
    public boolean addMedicalHistory(int id, String entry) {
        Patient patient = search(id);
        if (patient == null) {
            return false;
        }
        patient.addHistory(entry);
        return true;
    }

    // ---------------- DELETE ----------------

    /** Deletes a patient by ID. Returns false if not found. */
    public boolean delete(int id) {
        if (search(id) == null) {
            return false;
        }
        root = deleteRec(root, id);
        size--;
        return true;
    }

    private Node deleteRec(Node node, int id) {
        if (node == null) {
            return null;
        }
        if (id < node.patient.getId()) {
            node.left = deleteRec(node.left, id);
        } else if (id > node.patient.getId()) {
            node.right = deleteRec(node.right, id);
        } else {
            // Case 1 and 2: zero or one child
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }
            // Case 3: two children -> copy the in-order successor, then delete it
            Node successor = node.right;
            while (successor.left != null) {
                successor = successor.left;
            }
            int successorId = successor.patient.getId();
            node.patient = successor.patient;
            node.right = deleteRec(node.right, successorId);
        }
        return node;
    }

    // ---------------- SORTED DISPLAY ----------------

    /** Returns all patients sorted by ID (in-order traversal). */
    public List<Patient> inOrder() {
        List<Patient> result = new ArrayList<>();
        inOrderRec(root, result);
        return result;
    }

    private void inOrderRec(Node node, List<Patient> result) {
        if (node == null) {
            return;
        }
        inOrderRec(node.left, result);
        result.add(node.patient);
        inOrderRec(node.right, result);
    }
}
