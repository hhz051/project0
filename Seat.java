public class Seat {
     private final int id;
     private String owner;
     public Seat(int id){
         this.id=id;
     }
     public int getId(){
         return this.id;
     }
     public boolean isBooked(){
         if(this.owner!=null){
             return true;
         }
         else {
             return false;
         }
     }
     public boolean reserve(String owner){
         if(this.isBooked()){
             return false;
         }
         else{
             this.owner=owner;
             return true;
         }
     }
     public boolean cancel(String owner){
         if(this.isBooked()){
             if(this.owner.equals(owner)){
                 this.owner=null;
                 return true;
             }
             else{
                 System.out.println("取消失败，该座位由其他用户预约。");
                 return false;
             }
         }
         else{
             System.out.println("座位未被预约。");
             return false;
         }
     }


}
