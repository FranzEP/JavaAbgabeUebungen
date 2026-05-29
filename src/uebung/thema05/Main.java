package uebung.thema05;

import java.util.ArrayList;
import java.util.Collections;

class Menge {
    private ArrayList<Integer> elemente;

    public Menge() {
        this.elemente = new ArrayList<>();
    }

    public void add(int e) {
        if (!elemente.contains(e)) {
            elemente.add(e);
        }
    }

    public ArrayList<Integer> getElemente() {
        return elemente;
    }

    // Vereinigung (A ∪ B)
    public Menge vereinigung(Menge b) {
        Menge result = new Menge();
        for (int e : this.elemente) result.add(e);
        for (int e : b.getElemente()) result.add(e);
        return result;
    }

    // Durchschnitt (A ∩ B)
    public Menge durchschnitt(Menge b) {
        Menge result = new Menge();
        for (int e : this.elemente) {
            if (b.getElemente().contains(e)) {
                result.add(e);
            }
        }
        return result;
    }

    // Relatives Komplement / Differenz (A \ B)
    public Menge differenz(Menge b) {
        Menge result = new Menge();
        for (int e : this.elemente) {
            if (!b.getElemente().contains(e)) {
                result.add(e);
            }
        }
        return result;
    }

    // Symmetrische Differenz (A Δ B = (A \ B) ∪ (B \ A))
    public Menge symmetrischeDifferenz(Menge b) {
        Menge diffA = this.differenz(b);
        Menge diffB = b.differenz(this);
        return diffA.vereinigung(diffB);
    }

    @Override
    public String toString() {
        ArrayList<Integer> sorted = new ArrayList<>(elemente);
        Collections.sort(sorted);
        return sorted.toString();
    }
}

public class Main {
    public static void main(String[] args) {
        Menge m1 = new Menge();
        m1.add(1); m1.add(2); m1.add(3); m1.add(4);

        Menge m2 = new Menge();
        m2.add(3); m2.add(4); m2.add(5); m2.add(6);

        System.out.println("Menge 1: " + m1);
        System.out.println("Menge 2: " + m2);
        System.out.println("Vereinigung:             " + m1.vereinigung(m2));
        System.out.println("Durchschnitt:            " + m1.durchschnitt(m2));
        System.out.println("Differenz (M1 \\ M2):     " + m1.differenz(m2));
        System.out.println("Symmetrische Differenz:  " + m1.symmetrischeDifferenz(m2));
    }
}