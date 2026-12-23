public class Book {
    private String bookID;
    private String bookName;
    private String author;
    private boolean isAvailability;

    public Book(String bookId,String bookName,String author,boolean isAvailability){
        this.bookID = bookId;
        this.bookName = bookName;
        this.author = author;
        this.isAvailability = isAvailability;
    }

    public String getBookId(){
        return bookID;
    }

    public String getBookName(){
        return bookName;
    }

    public String getAuthor(){
        return author;
    }

    public boolean getAvailability(){
        return isAvailability;
    }

    public void setAvailability(boolean status){
        this.isAvailability = status;
    }
}
