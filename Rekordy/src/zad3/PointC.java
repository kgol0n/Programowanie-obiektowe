package zad3;

public class PointC {
    private double x;
    private double y;

    public PointC(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public PointC(PointR punktr){
        this.x = punktr.x();
        this.y = punktr.y();
    }

    PointR convertToRecord(PointC punktC){
        return new PointR(punktC.x, punktC.y);
    }

    @Override
    public String toString() {
        return "PointC{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
