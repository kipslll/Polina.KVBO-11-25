package lab27;

import java.util.TreeSet;

public class PrioritySet {
    public static void main(String[] args) {

        TreeSet<Integer> queue = new TreeSet<Integer>();

        queue.add(8);
        queue.add(3);
        queue.add(15);
        queue.add(1);
        queue.add(10);
        queue.add(6);
        queue.add(20);
        queue.add(4);
        queue.add(12);
        queue.add(2);

        System.out.println("Очередь с приоритетом:");
        System.out.println(queue);

        System.out.println("Извлеченные элементы:");

        for (int i = 0; i < 3; i++) {
            int element = queue.first();

            System.out.println(element);

            queue.remove(element);
        }

        System.out.println("Оставшиеся элементы:");
        System.out.println(queue);
    }
}
