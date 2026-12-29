package software.ulpgc.katas;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

public class Person {
    private final String name;
    private final LocalDate birthday;

    public Person(String name, LocalDate birthday) {
        this.name = Objects.requireNonNull(name, "El nombre es obligatorio");
        this.birthday = Objects.requireNonNull(birthday, "La fecha de nacimiento es obligatoria");
        if (name.isBlank()) {
            throw new IllegalArgumentException("El nombre está vacío");
        }
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public int getAge() {
        return ageOn(LocalDate.now());
    }

    public int ageOn(LocalDate date) {
        if (birthday.isAfter(date)) {
            throw new IllegalArgumentException("La fecha es anterior al nacimiento");
        }
        return Period.between(birthday, date).getYears();
    }
}