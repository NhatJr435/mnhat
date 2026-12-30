
import java.util.Scanner;

public class bai5 {
    int Dai;
    int Rong;
    static Scanner sc = new Scanner(System.in);
    public bai5() {
        Dai = 0;
        Rong = 0;
    }
    public bai5(int dai, int rong) {
        this.Dai = dai;
        this.Rong = rong;
    }
    public void nhap_hcn() {

        System.out.print("chieu dai: ");
        Dai = sc.nextInt();

        System.out.print("chieu rong: ");
        Rong = sc.nextInt();
    }

    public int dien_tich() {
        return Dai * Rong;
    }
    public void isSquare() {

        if (Dai == Rong) {
            System.out.println(" Hinh Vuong");
        } else {
            System.out.println( "Hinh Chu Nhat");
        }
    }
    public static void main(String[] args) {
        bai5 hcn = new bai5();
        hcn.nhap_hcn();
        System.out.println("Dien tich HCN: " + hcn.dien_tich());
        hcn.isSquare();
        sc.close();
    }
}
