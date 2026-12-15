import java.util.List;

public class Seat {
     private final int id;
     private final boolean isnearwindow;
     private final boolean ishassocket;
     public Seat(int id,boolean isnearwindow,boolean ishassocket){
         this.id=id;
         this.isnearwindow=isnearwindow;
         this.ishassocket=ishassocket;
     }
     public boolean Isnearwindow(){
         return this.isnearwindow;
    }
    public boolean Ishassocket(){
         return this.ishassocket;
    }
    public int getId(){
        return this.id;
    }
    public boolean matches(boolean needWindow, boolean needSocket){
         if(needWindow){
             if(needSocket){
                 return this.isnearwindow&&this.ishassocket;
             }
             else{
                 return this.isnearwindow;
             }
         }
         else{
             if(needSocket){
                 return this.ishassocket;
             }
             else{
                 return true;
             }
         }
    }
}
