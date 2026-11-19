package lms.model;

public class DVD extends LibraryItem{
    private int durationMinutes;
    public DVD(String title, String id,int durationMinutes){
        super(title, id);
        setDurationMinutes(durationMinutes);
    }

    public void setDurationMinutes(int durationMinutes) {
        if(durationMinutes<=0){
            throw new IllegalArgumentException("Duration minitues can not be negative.");
        }
            this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return daysLate*25.0;
    }
}
