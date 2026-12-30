
import java.util.Scanner;
class SanPhamB7 {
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
        System.out.println("Ten: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }
}

public class Bai7_SanPham {
    public static void main(String[] args) {
        SanPhamB7 sp1 = new SanPhamB7();
        SanPhamB7 sp2 = new SanPhamB7();

        System.out.println(" san pham thu 1:");
        sp1.nhap();
        System.out.println("\n san pham thu 2:");
        sp2.nhap();
        System.out.println("\nThong tin san pham 1:");
        sp1.xuat();
        System.out.println("\nThong tin san pham 2:");
        sp2.xuat();
    }
}
