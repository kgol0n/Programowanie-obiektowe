import zad1.BookDTO;

void main() {
    BookDTO book = new BookDTO("Zbrodnia i kara", "Fiodor Dostojewski", 19.99, 2024);
    BookDTO book2 = new BookDTO("Zbrodnia i kara", "Fiodor Dostojewski", 19.99, 2023);
    System.out.println(book.title());
    System.out.println(book2.equals(book));
}
