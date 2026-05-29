package uebung.thema03;

import java.util.ArrayList;
import java.util.List;

class Eintrag {
    protected String name;
    protected String telNr;

    public Eintrag(String name, String telNr) {
        this.name = name;
        this.telNr = telNr;
    }

    protected String formatiereEintrag(String zusatz) {
        StringBuffer sb = new StringBuffer(name);
        int fuellLaenge = 35; // Zielbreite für die Punkte

        while (sb.length() < fuellLaenge) {
            sb.append(".");
        }
        sb.append(telNr);

        if (zusatz != null && !zusatz.isEmpty()) {
            sb.append(" ").append(zusatz);
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return formatiereEintrag("");
    }
}

class Kneipe extends Eintrag {
    private int sterne;

    public Kneipe(String name, String telNr, int sterne) {
        super(name, telNr);
        this.sterne = sterne;
    }

    @Override
    public String toString() {
        String sterneString = "*".repeat(Math.max(0, sterne));
        return formatiereEintrag(sterneString);
    }
}

class Werkstatt extends Eintrag {
    private boolean tuevMoeglich;

    public Werkstatt(String name, String telNr, boolean tuevMoeglich) {
        super(name, telNr);
        this.tuevMoeglich = tuevMoeglich;
    }

    @Override
    public String toString() {
        return formatiereEintrag(tuevMoeglich ? "TÜV" : "");
    }
}

public class Main {
    public static void main(String[] args) {
        List<Eintrag> telefonbuch = new ArrayList<>();
        telefonbuch.add(new Eintrag("Meise, Martha", "123456"));
        telefonbuch.add(new Eintrag("Blume, Bärbel", "5882345"));
        telefonbuch.add(new Kneipe("Zum roten Ochsen", "77112233", 2));
        telefonbuch.add(new Kneipe("Zur Schmiede", "245566", 0));
        telefonbuch.add(new Werkstatt("Motordienst Seidel", "8956677", true));
        telefonbuch.add(new Werkstatt("Freie Werkstatt Heinze", "34152767", false));

        for (Eintrag e : telefonbuch) {
            System.out.println(e);
        }
    }
}
