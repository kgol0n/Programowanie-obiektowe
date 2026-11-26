package zad7;

import java.util.ArrayList;

public class Main {
    static void main(String[] args) {
        double[] grades = {3.0, 4.5, 5.0, 2.0};
        Student student = new Student("Jan", "Kowalski", grades);
        System.out.println(student.averageGrades());
    }
}
