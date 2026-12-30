
import java.util.Scanner;
class SanPham11 {
    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;
    public SanPham11(String ma, String ten, double gia, int soLuong) {
        this.maSanPham = ma;
        this.tenSanPham = ten;
        setDonGia(gia);
        setSoLuongTonKho(soLuong);
    }
    public String getMaSanPham() {
        return maSanPham;
    }
    public void setMaSanPham(String ma) {
        this.maSanPham = ma;
    }
    public String getTenSanPham() {
        return tenSanPham;
    }
    public void setTenSanPham(String ten) {
        this.tenSanPham = ten;
    }
    public double getDonGia() {
        return donGia;
    }
    public void setDonGia(double gia) {
        if (gia > 0) {
            this.donGia = gia;
        } else {
            System.out.println("Don gia khong hop le!");
        }
    }
    public int getSoLuongTonKho() {
        return soLuongTonKho;
    }
    public void setSoLuongTonKho(int soLuong) {
        if (soLuong >= 0) {
            this.soLuongTonKho = soLuong;
        } else {
            System.out.println("So luong khong hop le!");
        }
    }
    public double tinhTongGiaTriTonKho() {
        return donGia * soLuongTonKho;
    }
    public void banHang(int soLuongBan) {
        if (soLuongBan > 0 && soLuongBan <= soLuongTonKho) {
            soLuongTonKho = soLuongTonKho - soLuongBan;
            System.out.println("Ban hang thanh cong!");
        } else {
            System.out.println("Khong du hang trong kho!");
        }
    }
    public void hienThi() {
        System.out.println("Ma san pham: " + maSanPham);
        System.out.println("Ten san pham: " + tenSanPham);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong ton kho: " + soLuongTonKho);
        System.out.println("Tong gia tri ton kho: "
                + tinhTongGiaTriTonKho());
    }
}

public class Bai11_SanPham {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" ma san pham: ");
        String ma = sc.nextLine();
        System.out.print(" ten san pham: ");
        String ten = sc.nextLine();
        System.out.print(" don gia: ");
        double gia = sc.nextDouble();
        System.out.print(" so luong ton kho: ");
        int soLuong = sc.nextInt();
        SanPham11 sp = new SanPham11(ma, ten, gia, soLuong);
        System.out.println("\nThong tin san pham:");
        sp.hienThi();
        System.out.print("\n so luong muon ban: ");
        int sl = sc.nextInt();
        sp.banHang(sl);
        System.out.println("\nThong tin sau khi ban:");
        sp.hienThi();
        sc.close();
    }
}

