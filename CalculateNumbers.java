import java.util.Scanner;

public class CalculateNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        int sum = 0;
        int avg = 0;
        int max = 0;
        int min = 0;
        int even = 0;
        int odd = 0;

        while (true) {
            IO.print("กรุณาป้อนตัวเลข(-1 เพื่อหยุด): ");
            int n = sc.nextInt();

            if (n == -1) {
                break;
            }

        }

        System.out.println("จำนวน = " + count);
        System.out.println("ผลรวม = " + sum);
        System.out.println("เฉลี่ย = " + avg);
        System.out.println("มากสุด = " + max);
        System.out.println("น้อยสุด = " + min);
        System.out.println("คู่ = " + even);
        System.out.println("คี่ = " + odd);

    }
}