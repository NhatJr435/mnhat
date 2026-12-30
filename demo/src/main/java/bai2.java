
import java.util.Scanner;

public class bai2 {
    String hoTen;
    String cccd;
    public bai2() {
        hoTen = "";
        cccd = "";
    }

    public boolean nhap() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ho ten: ");
        if (!sc.hasNextLine()) {
            System.out.println("Khong nhan duoc ho ten. Hay chay chuong trinh trong terminal va nhap du lieu.");
            return false;
        }
        hoTen = sc.nextLine();

        System.out.print(" CCCD: ");
        if (!sc.hasNextLine()) {
            System.out.println("Khong nhan duoc CCCD. Hay nhap ca ho ten va CCCD.");
            return false;
        }
        cccd = sc.nextLine();
        return true;
    }

    public void xuat() {

        System.out.println("Ho ten: " + hoTen);
        System.out.println("CCCD: " + cccd);
    }
    // Ham main
    public static void main(String[] args) {

        bai2 nv = new bai2();

        if (!nv.nhap()) {
            return;
        }

        System.out.println("\nThong tin nhan vien:");
        nv.xuat();
    }
}

