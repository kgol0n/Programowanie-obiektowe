package d3;

public class Main {
    static void main() {
        Email e = new Email();
        Uzytkownik u = new Uzytkownik(e);

        u.powiadomOModernizacji("Modernizacja trwa...");
    }
}
