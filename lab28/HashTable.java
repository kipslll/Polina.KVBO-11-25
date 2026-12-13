package lab28;

public class HashTable {
    private static final int SIZE = 10;

    private Double[] keys = new Double[SIZE];
    private String[] values = new String[SIZE];

    public int hash(double key) {
        double number = Math.abs(key);

        long a = (long) number;
        long b = (long) ((number - a) * 1000000);
        long c = key < 0 ? 1 : 0;

        long result = a * 35 + b * 17 + c * 101;

        return (int) Math.floorMod(result, SIZE);
    }

    public void put(double key, String value) {
        int index = hash(key);

        for (int i = 0; i < SIZE; i++) {
            int position = (index + i) % SIZE;

            if (keys[position] == null || keys[position].equals(key)) {
                keys[position] = key;
                values[position] = value;
                return;
            }
        }

        throw new IllegalStateException("Хеш-таблица заполнена");
    }

    public String get(double key) {
        int index = hash(key);

        for (int i = 0; i < SIZE; i++) {
            int position = (index + i) % SIZE;

            if (keys[position] == null) {
                return null;
            }

            if (keys[position].equals(key)) {
                return values[position];
            }
        }

        return null;
    }
}
