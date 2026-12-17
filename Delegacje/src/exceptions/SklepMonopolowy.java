package exceptions;

public class SklepMonopolowy {
    public static void sprawdzWiek(int wiek){
        if(wiek >= 18){
            System.out.println("Transakcja moze sie odbyc.");
        } else {
            throw new IllegalArgumentException("Odebranie koncesji! Zwijaj biznes.");
        }
    }
    public static void sprawdzCzas(int godzina) throws ProhibicjaException {
        if(godzina >= 6 && godzina <= 21){
            System.out.println("Prohibicja nie obowiązuje, sprzedaż możliwa");
        } else{
            throw new ProhibicjaException("Prohibicja, odmowa!");
        }
    }

    static void main(){
//        try{
//            sprawdzWiek(25);
//        } catch (IllegalArgumentException e) {
//            System.out.println(e.getMessage());
//        }
//
//        try{
//            sprawdzWiek(17);
//        } catch (IllegalArgumentException e) {
//            System.out.println(e.getMessage());
//        }
//
//        try{
//            sprawdzCzas(8);
//        } catch (ProhibicjaException e) {
//            System.out.println(e.getMessage());
//        }

        try{
            sprawdzCzas(23);
            sprawdzWiek(17);
        } catch (ProhibicjaException | IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

    }
}
