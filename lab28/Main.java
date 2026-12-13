package lab28;

import java.util.HashMap;

public class Main {

    public static HashMap<String, String> createMap() {

        HashMap<String, String> map = new HashMap<String, String>();

        map.put("Щеглова", "Полина");
        map.put("Журавлева", "Светлана");
        map.put("Семенова", "Ярослава");
        map.put("Снежнов", "Дмитрий");
        map.put("Петров", "Дмитрий");
        map.put("Чернова", "Мария");
        map.put("Чертов", "Дмитрий");
        map.put("Иванов", "Иван");
        map.put("Михайлова", "Мария");
        map.put("Новикова", "Елена");

        return map;
    }

    public static int getSameFirstNameCount(
            HashMap<String, String> map) {

        int count = 0;

        for (String name : map.values()) {
            int number = 0;

            for (String otherName : map.values()) {
                if (name.equals(otherName)) {
                    number++;
                }
            }

            if (number > 1) {
                count++;
            }
        }

        return count;
    }

    public static int getSameLastNameCount(
            HashMap<String, String> map) {

        int count = 0;

        for (String surname : map.keySet()) {
            int number = 0;

            for (String otherSurname : map.keySet()) {
                if (surname.equals(otherSurname)) {
                    number++;
                }
            }

            if (number > 1) {
                count++;
            }
        }

        return count;
    }
}
