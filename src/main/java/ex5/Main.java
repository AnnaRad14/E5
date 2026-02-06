package ex5;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> friends = new ArrayList<>();

        friends.add("Anna");
        friends.add("Bob");
        friends.add("Ammy");
        friends.add("Valentyn");

        System.out.println("Список друзів: " + friends);
        Collections.sort(friends);
        System.out.println("Відсортований список друзів: " + friends);
    }
}
