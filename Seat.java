public class Seat {
     private final int id;
     private boolean booked=false;
     public Seat(int id){
         this.id=id;
     }
     public int getId(){
         return this.id;
     }
     public boolean isBooked(){
         return this.booked;
     }
     public boolean reserve(){
         if(this.booked){
             return false;
         }
         else{
             this.booked=true;
             return true;
         }
     }
     public boolean cancel(){
         if(this.booked){
             this.booked=false;
             return true;
         }
         else{
             return false;
         }
     }


}
