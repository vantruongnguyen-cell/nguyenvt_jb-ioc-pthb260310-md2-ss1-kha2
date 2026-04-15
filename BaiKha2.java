package BaiTapVeNhaSession1;

import java.util.Scanner;

public class BaiKha2 {
    static void main() {
        int firstNumber, secondNumber;
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số thứ nhất (firstNumber): ");
        firstNumber = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập số thứ hai (secondNumber): ");
        secondNumber = Integer.parseInt(sc.nextLine());

        int tong = firstNumber+secondNumber;
        int hieu = firstNumber-secondNumber;
        int thuong = firstNumber/secondNumber;
        int du = firstNumber%secondNumber;
        System.out.println("--- Kết quả ---");
        System.out.println("firstNumber = " + firstNumber);
        System.out.println("secondNumber = " + secondNumber);
        System.out.println("Tổng = "+ tong);
        System.out.println("Hiệu = "+ hieu);
        System.out.println("Thương = "+thuong);
        System.out.println("Phần dư = "+du);
    }
}
