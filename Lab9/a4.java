package Lab9;

import java.util.Scanner;

class Book{

    private String author_name;

    Book(String author_name){
        this.author_name=author_name;
    }

    public String getAuthorName(){
        return this.author_name;
    }

    public void display(){
        System.out.println("Main Book class");
        System.out.println("Author name :- "+author_name);
    }

}

class book_publication extends Book{

    private String title;

    book_publication(String author_name,String title) {
        super(author_name);
        this.title=title;
    }

    @Override
    public void display(){
        System.out.println("Book Publication");
        System.out.println("Author name :- "+getAuthorName());
        System.out.println("Book title :- "+title);
    }

}

class paper_publication extends Book{

    private String title;

    paper_publication(String author_name,String title) {
        super(author_name);
        this.title=title;
    }

    @Override
    public void display(){
        System.out.println("Paper Publication");
        System.out.println("Author name :- "+getAuthorName());
        System.out.println("Book title :- "+title);
    }

}

public class a4 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter author name :- ");
        String author_name = sc.nextLine().trim();

        System.out.print("Enter type :- ");
        String type = sc.nextLine().trim();

        System.out.print("Enter book/paper title :- ");
        String title = sc.nextLine().trim();

        Book b;

        if (type.equalsIgnoreCase("Book")) {
            b = new book_publication(author_name, title);
        }
        else if (type.equalsIgnoreCase("Paper")) {
            b = new paper_publication(author_name, title);
        }
        else{
            System.out.println("Invalid Input (type must be 'Book' or 'Paper').");
            sc.close();
            return;
        }
        
        b.display();

        sc.close();
    }
    
}
