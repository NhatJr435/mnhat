
import java.util.Scanner;

class SanPhamB6 {
    String tenSp;
    double donGia;
    double giamGia;
    static Scanner sc = new Scanner(System.in);
    public void nhap() {
        System.out.print(" ten san pham: ");
        tenSp = sc.nextLine();
        System.out.print(" don gia: ");
        donGia = sc.nextDouble();
        System.out.print(" giam gia: ");
        giamGia = sc.nextDouble();
        sc.nextLine();
    }
    public double getThueNhapKhau() {
        return donGia * 0.1;
    }
    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }
}
public class bai6 {
    public static void main(String[] args) {
        SanPhamB6 sp = new SanPhamB6();
        sp.nhap();
        System.out.println("\nThong tin san pham:");
        sp.xuat();
    }
}
