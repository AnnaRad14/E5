package ex4;

import java.util.ArrayList;
import java.util.ListIterator;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            numbers.add(i);
        }

        ListIterator<Integer> iterator = numbers.listIterator();
        while (iterator.hasNext()) {
            int number = iterator.next();
            iterator.set(number + 1);
        }

        System.out.println("Список після збільшення на 1: " + numbers);
    }
}

