import java.util.Random;
public class Held {
    private Random random = new Random();	
    public String name;
    public int angriff;
    public int leben;
    public Waffe waffe;

    public Held (int angriff, int leben, String name){
        this.angriff = angriff;
        this.leben = leben;
        this.name = name;
    }

    public void setLeben(int newleben) {
        leben = newleben;
    }

    public void equipWaffe(Waffe newwaffe){
        waffe = newwaffe;
        setAngriff(angriff + newwaffe.angriff);
        System.out.println(name +" hat die Waffe" + newwaffe.name + " aufgegriffen.");
        System.out.println(name + " s neuer Angriff beträgt: " + angriff);
    }

    public void setAngriff(int newangriff){
        angriff = newangriff;
    }

    public void kaempfen(Monster monster){
        int ranangriff = random.nextInt(angriff+1);
        int rananriffmonster = random.nextInt(monster.angriff+1);
        if(ranangriff > rananriffmonster){
            monster.setLeben(monster.leben - ranangriff);
            System.out.println(name + " schlägt" + " " + monster.name +" " + Integer.toString(angriff));
        }  
        else {
           leben -= rananriffmonster;
           System.out.println(monster.name + " schlägt" + " " +  monster.name + " " + Integer.toString(angriff));
        }
    }

	public static void main (String[] arguments) {

	}
}