package zad3;

public record PointR(double x, double y) {
    PointC convertToClass(PointR punktr){
        return new PointC(punktr);
    }
}
