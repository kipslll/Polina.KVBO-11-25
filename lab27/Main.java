package lab27;

public class Main {
    public static void main(String[] args) {

        Hashtab.hashtabInit();

        Hashtab.hashtabAdd("cat", "кошка");
        Hashtab.hashtabAdd("dog", "собака");
        Hashtab.hashtabAdd("hamster", "хомяк");
        Hashtab.hashtabAdd("cow", "корова");
        Hashtab.hashtabAdd("goat", "коза");
        Hashtab.hashtabAdd("goose", "гусь");
        Hashtab.hashtabAdd("duck", "утка");
        Hashtab.hashtabAdd("lion", "лев");
        Hashtab.hashtabAdd("fox", "лиса");
        Hashtab.hashtabAdd("whale", "кит");

        System.out.println("Словарь:");

        for (String key : Hashtab.table.keySet()) {
            System.out.println(key + " - "
                    + Hashtab.hashtabLookup(key));
        }

        System.out.println("Количество элементов: "
                + Hashtab.table.size());

        System.out.println("\nПоиск элемента:");

        String key = "fox";

        String value = Hashtab.hashtabLookup(key);

        if (value != null) {
            System.out.println("Найден элемент: "
                    + key + " - " + value);
        } else {
            System.out.println("Элемент не найден");
        }

        System.out.println("\nУдаление элемента:");

        Hashtab.hashtabDelete(key);

        if (Hashtab.hashtabLookup(key) == null) {
            System.out.println("Элемент удален");
        }

        System.out.println("Количество элементов после удаления: "
                + Hashtab.table.size());

    }
}
