package lab28;

public class MainHash {
    public static void main(String[] args) {
        HashTable table = new HashTable();

        table.put(12.3456, "Первый");
        table.put(-7.8912, "Второй");
        table.put(25.1234, "Третий");
        table.put(3.1415, "Четвертый");

        System.out.println(table.get(12.3456));
        System.out.println(table.get(-10.1312));
        System.out.println(table.get(20.1234));
        System.out.println(table.get(3.1415));
    }
}
