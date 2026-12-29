package software.ulpgc.katas;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PersonTest {
    @Test
    void calculatesAgeBeforeAndAfterBirthday() {
//        Person carmen = new Person("Carmen", LocalDate.of(2020, 3, 10));
//
//        assertEquals(3, carmen.ageOn(LocalDate.of(2024, 3, 9)));
//        assertEquals(4, carmen.ageOn(LocalDate.of(2024, 3, 10)));

        Person marta = new Person("Marta", LocalDate.of(2001, 7, 15));

        assertEquals(23, marta.ageOn(LocalDate.of(2025, 7, 14)));
        assertEquals(24, marta.ageOn(LocalDate.of(2025, 7, 15)));
    }

    @Test
    void rejectsDatesBeforeBirthday() {
//        Person person = new Person("Carmen", LocalDate.of(2020, 3, 10));

//        assertThrows(
//                IllegalArgumentException.class,
//                () -> person.ageOn(LocalDate.of(2019, 1, 1))
//        );

        Person person1 = new Person("Marta", LocalDate.of(2001, 7, 15));

        assertThrows(
                IllegalArgumentException.class,
                () -> person1.ageOn(LocalDate.of(2000, 1, 1))
        );
    }
}
