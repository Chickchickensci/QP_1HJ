public class Monster {	
    public String name;
    public int angriff;
    public int leben;

    public Monster(int angriff, int leben, String name){
            this.angriff = angriff;
            this.leben = leben;
            this.name = name;
        }

    public void setAngriff(int newangriff){
            angriff = newangriff;
        }        

    public void setLeben(int newleben){
            leben = newleben;
    }
}