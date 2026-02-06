package zoo3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> animals = new ArrayList<>();

        animals.add("Лев");
        animals.add("Тигр");
        animals.add("Ведмідь");
        animals.add("Слон");
        animals.add("Жирафа");
        animals.add("Кенгуру");
        animals.add("Зебра");

        animals.remove(6);
        animals.remove(4);
        animals.remove(2);

        System.out.println("Список після видалення: " + animals);
        System.out.println("Розмір списку: " + animals.size());
    }
}

