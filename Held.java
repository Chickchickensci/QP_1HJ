public class Held {
    private String name;
    private int lebenspunkte;
    private int angriffskraft;

    public Held(String name, int lebenspunkte, int angriffskraft) {
        this.name = name;
        this.lebenspunkte = lebenspunkte;
        this.angriffskraft = angriffskraft;
    }

    // Der Held greift ein Monster an
    public void angriff(Monster ziel) {
        System.out.println(this.name + " greift " + ziel.getName() + " an und verursacht " + this.angriffskraft + " Schaden!");
        ziel.schadenNehmen(this.angriffskraft);
    }

    // Der Held erleidet Schaden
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
