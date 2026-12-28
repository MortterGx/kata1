package software.ulpgc.katas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

class PersonTest {
    @Test void calculatesAgeBeforeAndAfterBirthday() {
        Person person = new Person("Ana", LocalDate.of(2000, 5, 14));
        assertEquals(23, person.ageOn(LocalDate.of(2024, 5, 13)));
        assertEquals(24, person.ageOn(LocalDate.of(2024, 5, 14)));
    }
    @Test void rejectsFutureBirthdays() {
        Person person = new Person("Ana", LocalDate.of(2000, 5, 14));
        assertThrows(IllegalArgumentException.class, () -> person.ageOn(LocalDate.of(1999, 1, 1)));
    }
}
