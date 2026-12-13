package lab28;

import java.util.HashSet;
import java.util.TreeSet;

public class HashSetToTreeSet {
    public static void main(String[] args) {

        HashSet<String> set = new HashSet<String>();

        set.add("dog");
        set.add("cat");
        set.add("fox");
        set.add("lion");
        set.add("whale");

        System.out.println("HashSet: " + set);

        TreeSet<String> treeSet = new TreeSet<String>(set);

        System.out.println("TreeSet: " + treeSet);
    }
}
