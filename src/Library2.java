import java.util.ArrayList;
import java.util.List;

//simpler method
public class Library2 {
    private List<Book> books = new ArrayList<>();

    public void addBook(String bookname){
        books.add(new Book(bookname));
    }

    public void removeBook(String bookname){
        for (Book book : books){
            if (book.getTitle().equals(bookname)){
                books.remove(book);
                return;
            }
        }
            System.out.println("This book is not in our catalogue");

    }

    public void borrowBook(String bookname){
        for(Book book : books) {
            if (book.getTitle().equals(bookname) && !book.isBorrowed()) {
                book.setBorrowed(true);
                return;
            }
        }
            System.out.println("This book has either been borrowed or is not in our catalogue");

    }
    public void returnBook(String bookname){
        for (Book book : books){
            if (book.getTitle().equals(bookname) && book.isBorrowed()){
                    book.setBorrowed(false);
                    return;
            }
        }
            System.out.println("This book does not belong to our catalogue");
    }

    public void displayBooks(){
        for (Book book : books){
            if (!book.isBorrowed()){
                System.out.println(book.getTitle());
            }
        }
    }
}
