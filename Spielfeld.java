public class Spielfeld {
    public static void main(String[] args) {
        // Objekte instanzieren
        Held meinHeld = new Held("Siegfried", 100, 22);
        Monster boesesMonster = new Monster("Drache Fafnir", 85, 18);

        System.out.println("=== DER KAMPF BEGINNT ===");
        System.out.println(meinHeld.getName() + " tritt gegen " + boesesMonster.getName() + " an!\n");

        int runde = 1;

        // Kampf-Schleife: Läuft, solange beide am Leben sind
        while (meinHeld.istAmLeben() && boesesMonster.istAmLeben()) {
            System.out.println("--- Runde " + runde + " ---");

            // 1. Held greift an
            meinHeld.angriff(boesesMonster);

            // 2. Monster greift nur an, wenn es den Schlag des Helden überlebt hat
            if (boesesMonster.istAmLeben()) {
                boesesMonster.angriff(meinHeld);
            }

            System.out.println(); // Leerzeile für bessere Lesbarkeit
            runde++;
        }

        // Gewinner verkünden
        System.out.println("=== KAMPF BEENDET ===");
        if (meinHeld.istAmLeben()) {
            System.out.println("Sieg! " + meinHeld.getName() + " hat das Monster besiegt.");
        } else {
            System.out.println("Niederlage! " + boesesMonster.getName() + " war zu stark.");
        }
    }
}
