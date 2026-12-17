package org.example.studyroom;
import org.example.studyroom.enums.*;
import org.example.studyroom.model.*;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
public class SeatApp {
    private static void showMyReservations(List<Reservation> reservations, String username){
        System.out.println(username+"的预约历史");
        System.out.println("预约编号 座位号 日期 时段 状态");
        for(Reservation p:reservations){
            if(p.getUsername().equals(username)){
                System.out.println(p.getReserveId()+" "+p.getSeatId()+" "+p.getDate()+" "+p.getTimeSlot()+" "+p.getNowstatus());
            }
        }
    }
    private static boolean readInt(Scanner input ){
        if (!input.hasNext()) {
            return false;
        }
        if (!input.hasNextInt()) {
            input.next();  // 跳过刚才输错的内容
            System.out.println("请输入整数。");
            return false;
        }
        return true;
    }
    private static Reservation findReservation(List<Reservation> reservations,int number,LocalDate date,TimeSlot timeSlot){
        for(Reservation p:reservations){
            if(p.getSeatId()==number&&p.getTimeSlot()==timeSlot&&p.getDate().equals(date)&&p.getNowstatus()==ReservationStatus.ACTIVE){
                return p;
            }
        }
        return null;
    }
    private static Reservation findReservationByid(List<Reservation> reservations,int number){
        for(Reservation p:reservations){
            if(p.getReserveId()==number){
                return p;
            }
        }
        return null;
    }
    private static void showseat(Map<Integer,Seat> seats,List<Reservation> reservations,LocalDate date,TimeSlot timeSlot){
        System.out.println("自习室座位：");
        for( Seat seat : seats.values()){
            Reservation r=findReservation(reservations,seat.getId(),date,timeSlot);
            if(r!=null){
                System.out.println(seat.getId()+"号已被预约");
            }
            else{
                System.out.println(seat.getId()+"号空闲");
            }
        }

    }
    private static void findSeats(Map<Integer,Seat> seats,List<Reservation> reservations,LocalDate date,TimeSlot timeSlot,boolean nearwindow,boolean hassocket){
        int ans=0;
        for( Seat seat : seats.values()){
            Reservation r=findReservation(reservations,seat.getId(),date,timeSlot);
            if(r==null&&seat.matches(nearwindow,hassocket)){
                System.out.print(seat.getId()+" ");
                ans++;
            }
        }
        if(ans!=0) {
            System.out.println("号满足要求");
        }
        else{
            System.out.println("没有满足需求的座位");
        }
    }
    private static int availableseat(Map<Integer,Seat> seats,List<Reservation> reservations,LocalDate date,TimeSlot timeSlot){
        int res=0;
        for(Seat seat:seats.values()){
            Reservation r=findReservation(reservations,seat.getId(),date,timeSlot);
            if(r==null){
                res++;
            }
        }
        return res;
    }
    private static void reserveSeat(Map<Integer,Seat> seats,List<Reservation> reservations,int number,TimeSlot timeSlot,LocalDate date,String username){
        Reservation r=findReservation(reservations,number,date,timeSlot);
        if(r!=null){
            System.out.println("这个座位已被预约，请换一个。");
        }
        else{
            Reservation h=new Reservation(number,username,date,timeSlot);
            reservations.add(h);
            System.out.println("预约成功！你的座位是 " + number + " 号。");
        }
    }
    private static void cancelSeat(Map<Integer,Seat> seats,List<Reservation> reservations,int number,String username){
        Reservation r=findReservationByid(reservations,number);
        if (r == null) {
            System.out.println("没有该条预约记录");
        } else if (!r.getUsername().equals(username)) {
            System.out.println("只能取消自己的预约");
        } else if (r.getNowstatus() == ReservationStatus.CANCELLED) {
            System.out.println("该预约已取消，无法重复取消");
        } else {
            r.changeStatus();
            System.out.println("取消成功。");
        }

    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Map<Integer,Seat>seats=new HashMap<>();
        List<Reservation>reservations=new ArrayList<>();
        seats.put(1, new Seat(1, true, false));
        seats.put(2, new Seat(2, false, true));
        seats.put(3, new Seat(3, true, true));
        seats.put(4, new Seat(4, false, false));
        seats.put(5, new Seat(5, true, false));
        seats.put(6, new Seat(6, false, true));
        seats.put(7, new Seat(7, true, true));
        seats.put(8, new Seat(8, false, false));
        seats.putIfAbsent(12, new Seat(12, true, true));
        System.out.println("请输入用户名：");
        String username=input.next();
        TimeSlot timeSlot;
        while(true){
            System.out.println("1. 预约座位");
            System.out.println("2.输入预约编号取消预约");
            System.out.println("3. 查询个人预约历史");
            System.out.println("0. 退出系统");
            if (!readInt(input)) {
                continue;
            }
            int selection=input.nextInt();
            if(selection==0){
                break;
            }
            else if(selection==1){
                System.out.println("请输入预约时间YYYY-MM-DD");
                if (!input.hasNext()) {
                    break;
                }
                LocalDate date=LocalDate.parse(input.next());
                System.out.println("请输入预约时段");
                System.out.println("1代表上午");
                System.out.println("2代表下午");
                System.out.println("3代表晚上");
                if (!input.hasNext()) {
                    break;
                }
                if (!readInt(input)) {
                    continue;
                }

                int ans = input.nextInt();
                if(ans<=0||ans>3){
                    System.out.println("请输入1到3之间的数字");
                    continue;
                }
                if(ans==1){
                    timeSlot=TimeSlot.MORNING;
                }
                else if(ans==2){
                    timeSlot=TimeSlot.AFTERNOON;
                }
                else{
                    timeSlot=TimeSlot.EVENING;
                }
                showseat(seats,reservations,date,timeSlot);
                System.out.println("剩余座位数为：" + availableseat(seats,reservations,date,timeSlot));
                System.out.println("请输入需求,1代表靠窗，2代表有插座，3代表靠窗又有插座，4代表无需求");
                boolean nearwindow=false;
                boolean hassocket=false;
                if(!input.hasNext()){
                    break;
                }
                if (!readInt(input)) {
                    continue;
                }
                int need= input.nextInt();
                if(need < 1 || need > 4) {
                    System.out.println("请输入1到4之间的数字");

                }
                if(need==1){
                    nearwindow=true;
                    hassocket=false;
                }
                else if(need==2){
                    nearwindow=false;
                    hassocket=true;
                }
                else if(need==3) {
                    nearwindow = true;
                    hassocket = true;
                }
                findSeats(seats,reservations,date,timeSlot,nearwindow,hassocket);
                System.out.println("输入座位号预约,输入 0 退出：");

                if (!input.hasNext()) {
                    break;
                }
                if (!readInt(input)) {
                    continue;
                }

                int number = input.nextInt();
                if(number==0){
                    break;
                }
                if(!seats.containsKey(Math.abs(number))){
                    System.out.println("当前座位号不存在，请输入正确的座位号");
                    continue;
                }
                if(number<0){
                    System.out.println("请输入正数");
                }
                if(number>0){
                    reserveSeat(seats,reservations,number,timeSlot,date,username);
                }
            }
            else if(selection==2){
                System.out.println("请输入预约编号");
                if(!readInt(input)){
                    continue;
                }
                int renumber=input.nextInt();
                cancelSeat(seats,reservations,renumber,username);
            }
            else if(selection==3){
                showMyReservations(reservations,username);
            }

        }
        input.close();
    }
}
