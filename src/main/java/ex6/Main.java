package ex6;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> teachers = new ArrayList<>();

        teachers.add("Петренко");
        teachers.add("Іваненко");
        teachers.add("Сидоренко");
        teachers.add("Ковальчук");

        System.out.println("Список вчителів: " + teachers);

        int bestIndex = teachers.indexOf("Іваненко");
        int worstIndex = teachers.indexOf("Сидоренко");

        System.out.println("Індекс найкращого вчителя: " + bestIndex);
        System.out.println("Індекс не дуже вчителя: " + worstIndex);
    }
}

