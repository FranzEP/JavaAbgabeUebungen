package uebung.thema01;

public class Main {

    public static void main(String[] args) {
        long zahl = 9876543210L;
        long quersumme = berechneQuersumme(zahl);

        System.out.println("Die Quersumme der Zahl " + zahl + " ist: " + quersumme);
    }

    /**
     * Berechnet iterativ die Quersumme einer long-Zahl.
     */
    public static long berechneQuersumme(long n) {
        long summe = 0;
        // Für den Fall negativer Eingaben absichern
        n = Math.abs(n);

        while (n > 0) {
            summe += n % 10; // Letzte Ziffer addieren
            n /= 10;         // Letzte Ziffer abschneiden
        }

        return summe;
    }
}
