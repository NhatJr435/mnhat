
class HinhChuNhat {
    private double chieuDai;
    private double chieuRong;
    public HinhChuNhat() {
        chieuDai = 1.0;
        chieuRong = 1.0;
    }
    public HinhChuNhat(double dai, double rong) {
        setChieuDai(dai);
        setChieuRong(rong);
    }
    public double getChieuDai() {
        return chieuDai;
    }
    public void setChieuDai(double dai) {
        if (dai > 0) {
            this.chieuDai = dai;
        } else {
            System.out.println("Chieu dai khong hop le!");
        }
    }
    public double getChieuRong() {
        return chieuRong;
    }
    public void setChieuRong(double rong) {
        if (rong > 0) {
            this.chieuRong = rong;
        } else {
            System.out.println("Chieu rong khong hop le!");
        }
    }
    public double tinhChuVi() {
        return (chieuDai + chieuRong) * 2;
    }
    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }
    public boolean kiemTraHinhVuong() {
        return chieuDai == chieuRong;
    }
}

public class Bai12_HinhChuNhat {
    public static void main(String[] args) {
        HinhChuNhat hcn = new HinhChuNhat(5.0, 5.0);
        System.out.println("Chieu dai: " + hcn.getChieuDai());
        System.out.println("Chieu rong: " + hcn.getChieuRong());
        System.out.println("Chu vi: " + hcn.tinhChuVi());
        System.out.println("Dien tich: " + hcn.tinhDienTich());
        if (hcn.kiemTraHinhVuong()) {
            System.out.println("Day la hinh vuong");
        } else {
            System.out.println("Day la hinh chu nhat");
        }
    }
}
