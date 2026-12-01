package Week1Work;

class Book {
    String title;
    String author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Book Title: " + title +
               "\nAuthor: " + author +
               "\nPublication Year: " + year;
    }
}

public class Qno11 {
    public static void main(String[] args) {

        Book book1 = new Book("Java Programming",
                              "prakash", 2006);

        System.out.println(book1);
    }
}
