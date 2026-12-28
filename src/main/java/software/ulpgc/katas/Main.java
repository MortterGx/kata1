package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Lucía", LocalDate.of(2002, 5, 14));
        System.out.println(person.name() + " tiene " + person.age() + " años");
    }
}
