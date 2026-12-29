package software.ulpgc.katas;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
//        Person person = new Person("Carmen", LocalDate.of(2020, 3, 10));
        Person person1 = new Person("Marta", LocalDate.of(2001, 7, 15));
        System.out.println(person1.getName() + " tiene " + person1.getAge() + " años");
    }
}