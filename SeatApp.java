import java.util.Scanner;

// 在这个文件所在的文件夹打开 PowerShell，用本机的 JDK 22 运行：
// chcp 65001
// & "C:\Program Files\Java\jdk-22\bin\java.exe" "-Dstdout.encoding=UTF-8" .\SeatApp.java
// 第一次先输入 2，再输入 2，观察同一个座位能不能预约两次。
public class SeatApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. 每个座位只记两种状态。false 表示空闲，true 表示已预约。
        // 新建的 boolean 数组里，每个元素默认都是 false。
        boolean[] booked = new boolean[5];

        while (true) {
            // 2. 每轮都显示所有座位。数组下标从 0 开始，座位号从 1 开始。
            System.out.println("\n自习室座位");
            for (int i = 0; i < booked.length; i++) {
                if (booked[i]) {
                    System.out.println((i + 1) + " 号：已预约");
                } else {
                    System.out.println((i + 1) + " 号：空闲");
                }
            }
            // 练习：在这里显示剩余座位数。提示：在 for 循环前准备一个
            // 计数变量，每遇到一个空座就加 1。想想它为什么要在每轮重新计数。

            // 3. 读取一个座位号。输入 0 退出，输入其他无效内容就重新询问。
            System.out.println("输入座位号预约，输入 0 退出：");
            if (!input.hasNext()) {
                break;
            }
            if (!input.hasNextInt()) {
                input.next();  // 跳过刚才输错的内容
                System.out.println("请输入整数。");
                continue;
            }
            int number = input.nextInt();
            if (number == 0) {
                break;
            }
            if (number < 1 || number > booked.length) {
                System.out.println("请选择 1 到 " + booked.length + " 号座位。");
                continue;
            }

            // 4. 例如，2 号座位对应 booked[1]。只有空座才能预约。
            int index = number - 1;
            if (booked[index]) {
                System.out.println("这个座位已被预约，请换一个。");
            } else {
                booked[index] = true;
                System.out.println("预约成功！你的座位是 " + number + " 号。");
            }
        }
        input.close();
    }
}
