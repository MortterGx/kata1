package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person lucia = new Person("Lucía", LocalDate.of(2002, 5, 14));
        System.out.println(lucia.name() + " tiene " + lucia.age() + " años");
    }
}
