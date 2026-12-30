
class SanPhamB9 {
    private String tenSp;
    private double donGia;
    private double giamGia;
    public SanPhamB9(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }
    public SanPhamB9(String tenSp, double donGia) {

        this(tenSp, donGia, 0);
    }

    public String getTenSp() {
        return this.tenSp;
    }
    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }
    public double getDonGia() {
        return this.donGia;
    }
    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }
    public double getGiamGia() {
        return this.giamGia;
    }
    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }
    private double getThueNhapKhau() {
        return donGia * 0.1;
    }

    public void xuat() {
        System.out.println("Ten san pham: " + getTenSp());
        System.out.println("Don gia: " + getDonGia());
        System.out.println("Giam gia: " + getGiamGia());
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }
}

public class Bai9_SanPham {
    public static void main(String[] args) {
        SanPhamB9 sp1 = new SanPhamB9("Laptop", 15000000, 1000000);
        SanPhamB9 sp2 = new SanPhamB9("Chuot", 250000);
        sp2.setGiamGia(20000);
        System.out.println("San pham 1:");
        sp1.xuat();
        System.out.println("\nSan pham 2:");
        sp2.xuat();
    }
}
