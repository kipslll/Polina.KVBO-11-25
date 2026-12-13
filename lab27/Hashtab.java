package lab27;

import java.util.HashMap;

public class Hashtab {

    static HashMap<String, String> table;

    public static int hashtabHash(String key) {
        return key.hashCode();
    }

    public static void hashtabInit() {
        table = new HashMap<String, String>();
    }

    public static void hashtabAdd(String key, String value) {
        table.put(key, value);
    }

    public static String hashtabLookup(String key) {
        return table.get(key);
    }

    public static void hashtabDelete(String key) {
        table.remove(key);
    }
}
