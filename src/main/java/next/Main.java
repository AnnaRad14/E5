package next;

import java.util.ArrayList;

public class Main{
    public static void main(String[] args) {
        ArrayList<String> animals = new ArrayList<>();

        animals.add(0, "Лев");
        animals.add(1, "Тигр");
        animals.add(2, "Ведмідь");
        animals.add(3, "Слон");
        animals.add(4, "Жирафа");
        animals.add(6, "Кенгуру");
        animals.add(7, "Зебра");

        System.out.println("Список тварин у зоопарку: " + animals);
    }
}
