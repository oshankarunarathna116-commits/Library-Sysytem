import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<Member> members;
    
    public Library(){
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();

    }

    public void addBook(Book book){
        books.add(book);
        System.out.println("Book Added: " + book.getBookName());
    }

    public void addMember(Member member){
        members.add(member);
        System.out.println("Member added: " + member.getMemberName());
    }

    public void viewAllBook(){
        if(books.isEmpty()){
            System.out.println("No books in library");
        }else{
            for(Book book : books){
                System.out.println(book.getBookName());
            }
        }
    }
}
