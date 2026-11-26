package zad3;

public class Main {
    static void main(String[] args) {
        PointC punktc = new PointC(1,2);
        PointR punktr = new PointR(2,1);
        //skonwertowane
        PointR convertedC = punktc.convertToRecord(punktc);
        PointC convertedR = punktr.convertToClass(punktr);
        System.out.println(convertedC);
        System.out.println(convertedR);
    }
}
