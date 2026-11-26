package zad5;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public record Point2D(double x, double y) {
    double distanceTo(Point2D otherPoint){
        return (sqrt(pow((otherPoint.x - this.x), 2) + pow((otherPoint.y - this.y), 2)));
    }
}
