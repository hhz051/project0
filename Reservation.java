import java.time.LocalDate;
public class Reservation {
    private static int number=1000;
    private final int reserveId;
    private int id;
    private String username;
    private LocalDate date;
    private  TimeSlot timeslot;
    private status nowstatus;
    public Reservation(int id,String username,LocalDate date,TimeSlot timeSlot){
        this.id=id;
        this.username=username;
        this.date=date;
        this.timeslot=timeSlot;
        this.nowstatus=status.ACTIVE;
        reserveId=++number;
    }
    public int getSeatId() {
        return id;
    }
    public int getReserveId(){
        return reserveId;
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
    public status getNowstatus(){
        return nowstatus;
    }
    public void changeStatus(){
        this.nowstatus=status.CANCELLED;
    }
}
