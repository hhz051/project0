import java.util.Scanner;
public class SeatApp {
    private static void showseat(boolean[] booked){
        System.out.println("自习室座位：");
        for(int i=0;i<booked.length;i++){
            if(booked[i]){
                System.out.println((i+1)+"号：已预约");
            }
            else{
                System.out.println((i+1)+"号：空闲");
            }
        }
    }
    private static int availableseat(boolean[] booked){
        int res=0;
        for(int i=0;i<booked.length;i++){
            if(!booked[i]){
                res++;
            }
        }
        return res;
    }
    private static void reserveseat(boolean[] booked,int number){
        int i=number-1;
        if(booked[i]){
            System.out.println("这个座位已被预约，请换一个。");
        }
        else{
            booked[i]=true;
            System.out.println("预约成功！你的座位是 " + number + " 号。");
        }
    }
    private static void cancleseat(boolean[] booked,int number){
        int i=Math.abs(number)-1;
        if(booked[i]){
            System.out.println("取消成功。");
            booked[i]=false;
        }
        else{
            System.out.println("座位未被预约。");
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. 每个座位只记两种状态。false 表示空闲，true 表示已预约。
        // 新建的 boolean 数组里，每个元素默认都是 false。
        boolean[] booked = new boolean[8];
        while(true){
            showseat(booked);
            System.out.println("剩余座位数为：" + availableseat(booked));
            System.out.println("输入座位号预约，输入对应负数取消预约。输入 0 退出：");
        if (!input.hasNext()) {
                break;
            }
            if (!input.hasNextInt()) {
                input.next();  // 跳过刚才输错的内容
                System.out.println("请输入整数。");
                continue;
            }
            int number = input.nextInt();
            if (Math.abs(number) > booked.length||number==Integer.MIN_VALUE) {
                System.out.println("请选择 1 到 " + booked.length + " 号座位。");
                continue;
            }
            else if (number == 0) {
                break;
            }
            else if(number<0){
                cancleseat(booked,number);
            }
            else {
                reserveseat(booked,number);
            }
        }
        input.close();
    }
}
