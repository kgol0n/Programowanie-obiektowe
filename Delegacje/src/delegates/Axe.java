package delegates;

public class Axe implements Weapon{

    @Override
    public void attack() {
        System.out.println("Uderzono siekiera za 20 DMG");
    }
}
