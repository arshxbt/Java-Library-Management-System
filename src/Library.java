//import java.util.ArrayList;
//import java.util.List;
//
////this is a rougher method
//public class Library {
//
//    private List<String> books = new ArrayList<>();
//    private List<String> borrowedBooks = new ArrayList<>();
//    private List<String> availableBooks = new ArrayList<>();
//
//    public void addBook(String bookname){
//        books.add(bookname);
//        availableBooks.add(bookname);
//    }
//
//    public void removeBook(String bookname){
//        books.remove(bookname);
//        borrowedBooks.remove(bookname);
//        availableBooks.remove(bookname);
//    }
//
//    public void borrowBook(String bookname){
//        if (availableBooks.contains(bookname)){
//            borrowedBooks.add(bookname);
//            availableBooks.remove(bookname);
//        }
//        else {
//            System.out.println("This book is not available");
//        }
//    }
//
//    public void returnBook(String bookname){
//        if (borrowedBooks.contains(bookname)){
//            borrowedBooks.remove(bookname);
//            availableBooks.add(bookname);
//        }
//        else {
//            System.out.println("This book does not belong to us");
//        }
//    }
//
//    public void displayBooks(){
//        if (books.isEmpty()){
//            System.out.println("No book as been added to this library");
//        }else {
//            System.out.println("Books: " + books);
//        }
//        if (borrowedBooks.size() > 0){
//            System.out.println("Borrowed Books: " + borrowedBooks);
//        }
//        if (availableBooks.size() > 0){
//            System.out.println("Available Books: " + availableBooks);
//        }
//        else {
//            System.out.println("No available books");
//        }
//    }
//}
