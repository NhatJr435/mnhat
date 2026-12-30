
import java.util.Scanner;

public class bai3 {
    int x;
    int y;
    public bai3(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public int tinhTong() {
        return x + y;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" x: ");
        int x = sc.nextInt();
        System.out.print(" y: ");
        int y = sc.nextInt();
        bai3 pt = new bai3(x, y);
        System.out.println("Tong hai so la: " + pt.tinhTong());
        sc.close();
    }
}
