package delegates;

public class Bow implements Weapon{

    @Override
    public void attack() {
        System.out.println("Strzelono z luku za 10 DMG");
    }
}
