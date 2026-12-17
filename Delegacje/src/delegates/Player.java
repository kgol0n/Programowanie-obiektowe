package delegates;

public class Player {
    private Weapon bron;

    public Player(Weapon bron) {
        this.bron = bron;
    }

    public Weapon getBron() {
        return bron;
    }

    public void setBron(Weapon bron) {
        this.bron = bron;
    }

    public void zaatakuj(){
        bron.attack();
    }


}
