
class SanPhamB8 {
    String tenSp;
    double donGia;
    double giamGia;
    public SanPhamB8(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }
    public SanPhamB8(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }
    private double getThueNhapKhau() {
        return donGia * 0.1;
    }
    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }
}

public class Bai8_SanPham {
    public static void main(String[] args) {
        SanPhamB8 sp1 = new SanPhamB8("Laptop", 15000000, 1000000);
        SanPhamB8 sp2 = new SanPhamB8("Chuot", 250000);
        System.out.println("San pham 1:");
        sp1.xuat();
        System.out.println("\nSan pham 2:");
        sp2.xuat();
    }
}
