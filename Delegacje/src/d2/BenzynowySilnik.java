package d2;

public class BenzynowySilnik implements Silnik{
    @Override
    public void uruchom() {
        System.out.println("Silnik benzynowy działa");
    }

    @Override
    public void zatrzymaj() {
        System.out.println("Silnin benzynowy nie działa");
    }
}
