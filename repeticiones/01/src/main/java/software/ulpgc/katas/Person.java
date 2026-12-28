package software.ulpgc.katas;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

public record Person(String name, LocalDate birthday) {
    public Person {
        Objects.requireNonNull(name, "El nombre es obligatorio");
        Objects.requireNonNull(birthday, "La fecha es obligatoria");
        if (name.isBlank()) throw new IllegalArgumentException("El nombre está vacío");
    }

    public int age() {
        return ageOn(LocalDate.now());
    }

    public int ageOn(LocalDate date) {
        if (birthday.isAfter(date)) throw new IllegalArgumentException("La fecha de nacimiento es futura");
        return Period.between(birthday, date).getYears();
    }
}
