package uebung.thema02;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

class Person {
    private String name;
    private LocalDate gebDat;

    public Person(String name, LocalDate gebDat) {
        this.name = name;
        this.gebDat = gebDat;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getGebDat() { return gebDat; }
    public void setGebDat(LocalDate gebDat) { this.gebDat = gebDat; }

    public boolean geburtstag() {
        LocalDate heute = LocalDate.now();
        LocalDate geburtstagDiesesJahr = gebDat.withYear(heute.getYear());
        // True, wenn der Geburtstag dieses Jahr nach oder genau am heutigen Tag ist
        return !heute.isAfter(geburtstagDiesesJahr);
    }

    public int alter() {
        return Period.between(gebDat, LocalDate.now()).getYears();
    }

    @Override
    public String toString() {
        return String.format("%-15s | Alter: %3d | Hat noch Geburtstag: %s",
                name, alter(), (geburtstag() ? "Ja" : "Nein (schon gehabt)"));
    }
}

public class Main {
    public static void main(String[] args) {
        List<Person> personen = new ArrayList<>();
        personen.add(new Person("Ada Lovelace", LocalDate.of(1990, 12, 10)));
        personen.add(new Person("Alan Turing", LocalDate.of(1950, 2, 23)));
        personen.add(new Person("Grace Hopper", LocalDate.now().minusYears(30).plusDays(5)));

        System.out.println("Personenliste:");
        for (Person p : personen) {
            System.out.println(p);
        }
    }
}