package lms.model;

public class LibraryItem {
    private String id;
    private String title;
    private boolean isBorrowed;

    public  LibraryItem(String title, String id){
        setId(this.id);
        setTitle(this.title);
        this.isBorrowed=false;
    }

    public void setId(String id) {
        if(id==null||id.isBlank()){
            throw new IllegalArgumentException("Id can not be blank.");
        }
        this.id = id;
    }

    public void setTitle(String title) {
        if(title==null||title.isBlank()){
            throw new IllegalArgumentException("Title cannot be blank.");
        }
        this.title = title;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }
    public void borrowItem() {
        this.isBorrowed = true;
    }
    public void returnItem() {
        this.isBorrowed = false;
    }
    public double calculateLateFee(int daysLate) {
        return daysLate * 10.0;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id='" + id + "', title='" + title + "', borrowed=" + isBorrowed + "}";    }
}
