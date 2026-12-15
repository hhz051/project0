import java.time.LocalDate;
public class Reservation {
    private int id;
    private String username;
    private LocalDate date;
    private  TimeSlot timeslot;
    public Reservation(int id,String username,LocalDate date,TimeSlot timeSlot){
        this.id=id;
        this.username=username;
        this.date=date;
        this.timeslot=timeSlot;
    }
    public int getSeatId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public LocalDate getDate() {
        return date;
    }

    public TimeSlot getTimeSlot() {
        return timeslot;
    }
}
