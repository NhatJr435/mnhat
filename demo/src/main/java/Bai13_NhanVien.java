
import java.util.Scanner;
class NhanVien {
    private String maNhanVien;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;
    public NhanVien(String ma, String ten, double luong, int ngayCong) {
        this.maNhanVien = ma;
        this.hoTen = ten;
        setLuongCoBan(luong);
        setSoNgayCong(ngayCong);
    }
    public String getMaNhanVien() {
        return maNhanVien;
    }
    public void setMaNhanVien(String ma) {
        this.maNhanVien = ma;
    }
    public String getHoTen() {
        return hoTen;
    }
    public void setHoTen(String ten) {
        this.hoTen = ten;
    }
    public double getLuongCoBan() {
        return luongCoBan;
    }
    public void setLuongCoBan(double luong) {
        if (luong > 0) {
            this.luongCoBan = luong;
        } else {
            System.out.println("Luong khong hop le!");
        }
    }
    public int getSoNgayCong() {
        return soNgayCong;
    }
    public void setSoNgayCong(int ngayCong) {

        if (ngayCong >= 0 && ngayCong <= 31) {
            this.soNgayCong = ngayCong;
        } else {
            System.out.println("So ngay cong khong hop le!");
        }
    }
    public double tinhLuongThucLinh() {
        return luongCoBan * soNgayCong / 26.0;
    }
    public void hienthi() {
        System.out.println("Ma nhan vien: " + maNhanVien);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Luong co ban: " + luongCoBan);
        System.out.println("So ngay cong: " + soNgayCong);
        System.out.println("Luong thuc linh: "
                + tinhLuongThucLinh());
    }
}

public class Bai13_NhanVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" ma nhan vien: ");
        String ma = sc.nextLine();
        System.out.print(" ho ten: ");
        String ten = sc.nextLine();
        System.out.print(" luong co ban: ");
        double luong = sc.nextDouble();
        System.out.print(" so ngay cong: ");
        int ngayCong = sc.nextInt();
        NhanVien nv = new NhanVien(ma, ten, luong, ngayCong);
        System.out.println("\nThong tin nhan vien:");
        nv.hienthi();
        sc.close();
    }
}
