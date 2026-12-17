package d3;

public class Uzytkownik {
    private Powiadomienie p;

    public Uzytkownik(Powiadomienie p) {
        this.p = p;
    }

    void powiadomOModernizacji(String informacja){
        p.wyslij(informacja);
    }
}
