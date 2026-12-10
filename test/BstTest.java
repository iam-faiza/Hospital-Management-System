import java.util.*;
public class BstTest {
    public static void main(String[] a) {
        PatientBST t = new PatientBST();
        int[] ids = {50, 30, 70, 20, 40, 60, 80, 35, 45, 65};
        for (int id : ids) t.insert(new Patient(id, "P" + id, 30));
        check(t.insert(new Patient(40, "dup", 1)) == false, "duplicate rejected");
        // root 50 has two children -> two-children delete
        check(t.delete(50), "delete root (two children)");
        check(t.search(50) == null, "50 gone");
        // node 30 has two children
        check(t.delete(30), "delete 30 (two children)");
        check(t.search(30) == null && t.search(35) != null && t.search(40) != null, "tree intact after 30");
        check(t.delete(20) && t.delete(80), "delete leaf/one-child");
        check(!t.delete(999), "missing id returns false");
        List<Integer> keys = new ArrayList<>();
        for (Patient p : t.inOrder()) keys.add(p.getId());
        System.out.println("In-order after deletes: " + keys);
        check(keys.equals(Arrays.asList(35, 40, 45, 60, 65, 70)), "in-order sorted and correct");
        check(t.size() == 6, "size tracked = 6, got " + t.size());
        System.out.println("ALL BST TESTS PASSED");
    }
    static void check(boolean ok, String msg) {
        if (!ok) throw new AssertionError("FAILED: " + msg);
        System.out.println("ok  - " + msg);
    }
}
