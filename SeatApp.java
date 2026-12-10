import java.util.Scanner;
public class SeatApp {
    private static void showseat(Seat[] seats){
        System.out.println("自习室座位：");
        for(int i=0;i<seats.length;i++){
            if(seats[i].isBooked()){
                System.out.println((i+1)+"号：已预约");
            }
            else{
                System.out.println((i+1)+"号：空闲");
            }
        }
    }
    private static int availableseat(Seat[] seats){
        int res=0;
        for(int i=0;i<seats.length;i++){
            if(!seats[i].isBooked()){
                res++;
            }
        }
        return res;
    }
    private static void reserveSeat(Seat[] seats,int number,String username){
        int i=number-1;
        if(!seats[i].reserve(username)){
            System.out.println("这个座位已被预约，请换一个。");
        }
        else{
            System.out.println("预约成功！你的座位是 " + number + " 号。");
        }
    }
    private static void cancelSeat(Seat[] seats,int number,String username){
        int i=Math.abs(number)-1;
        if(seats[i].cancel(username)){
            System.out.println("取消成功。");
        }

    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. 每个座位只记两种状态。false 表示空闲，true 表示已预约。
        // 新建的 boolean 数组里，每个元素默认都是 false。
        Seat[] seats=new Seat[8];
        for(int i=0;i<seats.length;i++){
            seats[i]= new Seat(i+1);
        }
        while(true){
            showseat(seats);
            System.out.println("剩余座位数为：" + availableseat(seats));
            System.out.println("请输入用户名：");
        if (!input.hasNext()) {
                break;
            }
            String username=input.next();
            System.out.println("输入座位号预约，输入对应负数取消预约。输入 0 退出：");
            if (!input.hasNextInt()) {
                input.next();  // 跳过刚才输错的内容
                System.out.println("请输入整数。");
                continue;
            }
            int number = input.nextInt();
            if (Math.abs(number) > seats.length||number==Integer.MIN_VALUE) {
                System.out.println("请选择 1 到 " + seats.length + " 号座位。");
                continue;
            }
            else if (number == 0) {
                break;
            }
            else if(number<0){
                cancelSeat(seats,number,username);
            }
            else {
                reserveSeat(seats,number,username);
            }
        }
        input.close();
    }
}
