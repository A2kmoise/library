
class Book{


    private   boolean isAvailable  = true;
    private String title;
    private   String author;


    public Book( String title, String author){
        this.author =  author;
        this.title = title;
    }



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


 
    public void  BookInfo(){
        System.out.println("\n-Title of book: "+ title);
        System.out.println("Author of the book: "+ author);
        System.out.println("Book availability status : "+  (isAvailable ? "yes" : "no"));
    }

}

class   Person {
    String name;
    int id;

    public void performRole (){
        System.out.println(name + "is a person");
    }
}

class Pupil extends  Person {
    String department;

    public Pupil(String name, String department, int id){
        this.name = name;
        this.department = department;
        this.id = id;
    }

    @Override
    public void performRole() {
            System.out.println(name + "is a pupil in "+ department + "department");
    }

    void borrowBook(Book b) {
        if (b.isAvailable()) {
            b.setAvailable(false);
            System.out.println( "\n\n" +  name + " borrrowed a book called " + "'" +b.getTitle() +"'"+ " successfully");
        } else {
            System.out.print("The book is not available sorry!");
        }
    }
}


class Staffs extends Person {
    String department;
    public Staffs( String name, String department, int id){
        this.name = name;
        this.department = department;
        this.id = id;
    }

    void manageBook(Book b, boolean add){
if (add){
    b.setAvailable(true);
    System.out.println("\n\n" + name + " From the staff just created a book.");
}else{
    b.setAvailable(false);
    System.out.println("\n\n" + name + "Sorry you got no book right now.");
}
    }

    @Override
    public void performRole() {
        System.out.println(name + " is a staff member ");
    }
}

abstract class LibraryUser{
    String name;

    abstract void accessLibrary();
}

class StudentUser extends  LibraryUser{
    @Override
    void accessLibrary(){
        System.out.println("\nStudent able to borrow a book");
    }
}

class  StaffUser extends LibraryUser{
    @Override
    void accessLibrary() {
        System.out.println("\nStaff user is able to create a book");
    }
}
public class Main {
    public static void main(String[] args) {

Book book1 =  new Book("The rise of a legend", "Moise");
Book book2 = new Book("", "");
book2.setAuthor("Fine");
book2.setTitle("Benjamin franklin");
book2.setAvailable(false);


Person person1 = new Pupil("Mateo", "IT", 1);
Person person2 = new Staffs("Lavaro", "Bios", 3);
//TYPE CAST here i treated the person1 from the person class(parent) as the object of the Pupil class.
if (person1 instanceof  Pupil){
    ( (Pupil) person1).borrowBook(book1);
}

if (person2 instanceof  Staffs){
    ((Staffs) person2).manageBook(book2, true);
}


LibraryUser user1 = new StaffUser();
        user1.accessLibrary();
LibraryUser user2 = new StudentUser();
user2.accessLibrary();
        book1.BookInfo();
        book2.BookInfo();


    }
}