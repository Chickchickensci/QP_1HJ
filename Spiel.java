import java.util.Random;
public class Spiel {
    private Random random = new Random();
    public Waffe currentWaffe; 
    public void createWaffe(){
                if(random.nextInt(100) < 30){
                   currentWaffe = new Waffe(1,1,"Gabel");
                }
    }

        public static void main (String[] arguments) {
                Held Onion = new Held(10,20,"Onion");
                Monster Potato = new Monster(5,15,"Potato");
                

                while(Onion.leben >= 0 && Potato.leben >= 0){
                    int rundeAnzahl;
                    if(currentWaffe != null) {
                        Held.equipWaffe(currentWaffe);
                        System.out.println(Onion.name +" hat die Waffe" + currentWaffe.name + " aufgegriffen.");
                        System.out.println(Onion.name + " s neuer Angriff beträgt: " + Onion.angriff);
                     }
                        System.out.println("Die Runde" + " " + Integer.toString(rundeAnzahl) + "beginnt:");
                        Onion.kaempfen(Potato);
                        System.out.println("Leben von Onion:" + Onion.leben);
                        System.out.println("Leben von Potato:" + Potato.leben);
                        createWaffe();
                        rundeAnzahl ++;
                }

        if(Onion.leben > Potato.leben){
                System.out.println("Onion hat Potato besiegt");
        }
        else{
                System.out.println("Potato hat Onion besiegt");
        }
        }   
}