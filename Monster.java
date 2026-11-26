public class Monster {
    private String name;
    private int lebenspunkte;
    private int angriffskraft;

    public Monster(String name, int lebenspunkte, int angriffskraft) {
        this.name = name;
        this.lebenspunkte = lebenspunkte;
        this.angriffskraft = angriffskraft;
    }

    // Das Monster greift einen Helden an
    public void angriff(Held ziel) {
        System.out.println(this.name + " schlägt zurück und fügt " + ziel.getName() + " " + this.angriffskraft + " Schaden zu!");
        ziel.schadenNehmen(this.angriffskraft);
    }

    // Das Monster erleidet Schaden
    public void schadenNehmen(int schaden) {
        this.lebenspunkte -= schaden;
        if (this.lebenspunkte < 0) {
            this.lebenspunkte = 0;
        }
        System.out.println(this.name + " hat noch " + this.lebenspunkte + " Lebenspunkte.");
    }

    public boolean istAmLeben() {
        return this.lebenspunkte > 0;
    }

    public String getName() {
        return this.name;
    }
}
