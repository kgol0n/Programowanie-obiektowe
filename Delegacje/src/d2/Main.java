package d2;

public class Main {
    static void main() {
        Silnik engine = new BenzynowySilnik();
        Samochod s = new Samochod(engine);

        s.start();
        s.stop();
    }
}
