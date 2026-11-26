package zad7;

import java.util.ArrayList;

public record Student(String imie, String nazwisko, double[] oceny) {
    double averageGrades(){
        int length = this.oceny.length;
        double sum = 0;
        for(double grade : this.oceny){
            sum += grade;
        }
        return sum / length;
    }
}
