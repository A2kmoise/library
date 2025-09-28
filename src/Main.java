
class Book{

    //private fields
    private   boolean isAvailable  = true;
    private String title;
    private   String author;

    //constructor
    public Book( String title, String author){
        this.author =  author;
        this.title = title;
    }


    // Getters and setters
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public void setAvailable(boolean available) {
        isAvailable = available;
    }


    //Book info
    public void  BookInfo(){
        System.out.println("\n\nTitle of book: "+ title);
        System.out.println("Author of the book: "+ author);
        System.out.println("Book availability status : "+  (isAvailable ? "yes" : "no"));
    }

}

public class Main {
    public static void main(String[] args) {

Book book1 =  new Book("The rise of a legend", "Moise");
Book book2 = new Book("", "");
book2.setAuthor("Fine");
book2.setTitle("Benjamin franklin");
book2.setAvailable(false);

book1.BookInfo();
book2.BookInfo();



    }
}