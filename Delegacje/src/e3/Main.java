package e3;

public class Main {
    static void sprawdzFormatDanych(String dane) throws NiepoprawnyFormatDanychException{
        if(!(dane.contains("@")) | !(dane.contains("."))){
            throw new NiepoprawnyFormatDanychException("To nie jest email!");
        }
    }

    static void main() {
        String s1 = "mail@mail.com";
        String s2 = "toniejestemail";

        try{
            sprawdzFormatDanych(s1);
        } catch (NiepoprawnyFormatDanychException e) {
            System.out.println(e.getMessage());
        }

        try{
            sprawdzFormatDanych(s2);
        } catch (NiepoprawnyFormatDanychException e) {
            System.out.println(e.getMessage());
        }
    }
}
