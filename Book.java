package LibraryProject;
public class Book {

    int id;
    String title;
    boolean issued;

    Book(int id, String title){
        this.id = id;
        this.title = title;
        this.issued = false;
    }

    void display(){
        System.out.println("Book ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Issued: " + issued);
        System.out.println("------------------");
    }
}