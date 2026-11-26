public class Waffe {	
    public int magie;
    public int angriff;
    public String name;
    public int weaponRarity = 30;

    public Waffe(int magie, int angriff, String name){
            this.magie = magie;
            this.angriff = angriff;
            this.name = name;
        }

    public void setAngriff(Held held){
            held.setAngriff(held.angriff + angriff);
        }        

    public void setLeben(int new_leben){
            leben = new_leben;
    }
}