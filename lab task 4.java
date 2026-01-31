import java.util.ArrayList;
import java.util.Scanner;

class Book{
    int book_id;
    boolean is_avail;
    String title, author, category;

    Book(int id, String t, String a, boolean avail) {
        this.book_id = id;
        this.title = t;
        this.author = a;
        this.is_avail = avail;
    }

    void borrow(){
        this.is_avail = false;
    }

    void return_book(){
        this.is_avail = true;
    }

    void displayBookDetails(){
        System.out.println("--------------------");
        System.out.println("Book ID: " + book_id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Category: " + category);
        System.out.println("Available: " + is_avail);
        System.out.println("--------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Book> book = new ArrayList<Book>();

        Book book1 = new Book(123, "1984", "george orwell", false);
        Book book2 = new Book(101, "The Hobbit", "Tolkien", true);
        book.add(book1);
        book.add(book2);

        for(int i = 0; i < book.size(); i++){
            book.get(i).displayBookDetails();
        }

        System.out.println("please enter the name or author of the book want to borrow: ");
        String input = s.nextLine();
        for(int i = 0; i < book.size(); i++){
            Book b = book.get(i);
            if (b.title.equals(input) || b.author.equals(input)) {
                if(b.is_avail){
                    b.borrow();
                    System.out.println("BOOK HAS SUCCESSFULLY BORROWED");
                }
                else System.out.println("Book has already been borrowed");
            }
        }

        System.out.println("Enter the name of the book to return: ");
        String input2 = s.nextLine();
        for(int i = 0; i < book.size(); i++){
            Book b = book.get(i);
            // I changed input to input2 here so it works
            if (b.title.equals(input2)){
                b.return_book();
                System.out.println("BOOK RETURNED");
            }
        }

        System.out.println("\n--- AVAILABLE BOOKS ---");
        for(int i = 0; i < book.size(); i++){
            Book b = book.get(i);
            if(b.is_avail == true){
                b.displayBookDetails();
            }
        }

        System.out.println("\n--- BORROWED BOOKS ---");
        for(int i = 0; i < book.size(); i++){
            Book b = book.get(i);
            if(b.is_avail == false){
                b.displayBookDetails();
            }
        }
    }
}