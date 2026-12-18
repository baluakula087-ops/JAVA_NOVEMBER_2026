package labprograma.bookdriver01;


class Book{
    //Instance variables
    int bookId;
    String bookName;
    String author;
    double price;

    //1.Deafault Constructor
    Book(){
        bookId = 101;
        bookName = "Unknown";
        author = "Unknown";
        price = 0.0;
    }
    //2.Paramaeterized Constructor(4 parameters)
    Book(int bookId,String bookname,String author,double price){
        this.bookId=bookId;
        this.bookName=bookname;
        this.author=author;
        this.price=0.0;
    }

    //3.Overloaded  Constructor (2 parameters)
    Book(int bookId,String bookname){
        this.bookId=bookId;
        this.bookName=bookname;
        this.author="not assigned";
        this.price=0.0;

    }
    //4.Overloaded  Constructor (3 parameters)
    Book(int bookId,String bookname,String author ){
        this.bookId=bookId;
        this.bookName=bookname;
        this.author=author;
        this.price=0.0;

    }
    //Display method
    void display() {
        System.out.println("book Id   : " + bookId);
        System.out.println("book name : " + bookName);
        System.out.println("author    : " + author);
        System.out.println("price     : " + price);
        System.out.println("---------------------------");
    }

}

public class BookDriver {
    public static void main(String[] args) {

        //1. Calling Default Constructor
        Book b1 = new Book();

        //2. Calling Parameterized Constructor (4 parameters)
        Book b2 = new Book(101,"Java Programming","James Gosling",650.50);

        //3.Calling Overloaded Constructor(2 parameters)
        Book b3 = new Book(103,"Python Programming");

        //4. Calling Overloaded Constructor (3 parameters)
        Book b4 = new Book(104, "Effective Java","Joshua Bloch");

        //Display all objects
        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}



