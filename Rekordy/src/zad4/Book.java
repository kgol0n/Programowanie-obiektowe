package zad4;

public record Book(String title, String author, int yearOfPublication) {
    String describe(){
        return String.format("%s - %s (%d)", this.title, this.author, this.yearOfPublication);
    }
}
