package labprogram.bookdriver01;
class Book{
    int bookId;
    String bookName;
    String author;
    double price;
    Book(){
        bookId=101;
        bookName="unknow";
        author="unknow";
        price=0.0;
    }
    Book(int bookId,String bookName, String author, double price){
        this.bookId=bookId;
        this.bookName=bookName;
        this.author=author;
        this.price=price;
    }
    Book(int bookId,String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "not assigned";
        this.price=0.0;
    }
    Book(int bookId,String bookName, String author) {
        this.bookId=bookId;
        this.bookName=bookName;
        this.author=author;
        this.price=0.0;
    }
    void display(){
        System.out.println("Book ID : "+bookId);
        System.out.println("Book Name : "+bookName);
        System.out.println("Author : "+author);
        System.out.println("Price : "+price);
        System.out.println("_______________________");
    }

}

public class bookdriver {
    public static void main() {
        Book b1 = new Book();
        Book b2 = new Book(102, "java programing", "james", 650.01);
        Book b3 = new Book(103, "python programing");
        Book b4 = new Book(104, "java", "jeshua");
        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}
