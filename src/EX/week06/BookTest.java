package EX.week06;

class Book {
    String title;
    String author;

    Book(String title, String author) {
      this.title = title;
      this.author = author;
    }

    void printInfo() {
        System.out.println("Title : " + title);
        System.out.println("Author  " + author);
    }
}

class Ebook extends Book {
    int filesize;
    Ebook(String title, String author, int filesize) {
        super(title, author);
        this.filesize = filesize;
    }

    @Override
    void printInfo() {
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Filesize : " + filesize);
    }

}

public class BookTest {
    public static void main(String[] args) {
        Book b1 = new Book("The old Man and the Sea", "Ernest Hemingway");
        Ebook e1 = new Ebook("Harry Porter", "J. K. Rowling", 1024);
        b1.printInfo();
        e1.printInfo();
    }
}
