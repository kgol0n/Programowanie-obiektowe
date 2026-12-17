package d1;

public class Main {
    static void main() {
        StandardowyPrinter p = new StandardowyPrinter();
        Biuro b = new Biuro(p);
        b.drukujDokument("Tekst do wypisania");
    }
}
