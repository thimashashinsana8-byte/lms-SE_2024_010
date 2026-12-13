package lms.model;

public class Book extends LibraryItem{
    private String author;


    public Book(String title,String id,String author){
        super(title,id);
        setAuthor(author);
    }

    public void setAuthor(String author) {
        if(author ==null || author.isBlank()){
            throw new IllegalArgumentException("Author can not be Blank.");
        }
        this.author = author;
    }
    public String getAuthor() {
        return author;
    }

}
