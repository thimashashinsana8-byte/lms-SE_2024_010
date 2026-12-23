package lms.model;

public class Magazine extends LibraryItem {
    private int issueNumber;
    public Magazine(String id, String title, int issueNumber) {
        super(id, title);
        setIssueNumber(issueNumber);
    }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber<0) {
            throw new IllegalArgumentException("Issue Number can not be negative.");
        }
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate * 5.0;
    }
}
