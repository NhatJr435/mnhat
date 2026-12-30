
import java.util.Scanner;

class SinhVien10 {
    private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;
    public SinhVien10() {
        maSinhVien = "";
        hoTen = "";
        tuoi = 0;
        diemTrungBinh = 0;
    }
    public SinhVien10(String ma, String ten, int tuoi, double diem) {
        this.maSinhVien = ma;
        this.hoTen = ten;
        setTuoi(tuoi);
        setDiemTrungBinh(diem);
    }
    public String getMaSinhVien() {
        return maSinhVien;
    }
    public void setMaSinhVien(String ma) {
        this.maSinhVien = ma;
    }
    public String getHoTen() {
        return hoTen;
    }
    public void setHoTen(String ten) {
        this.hoTen = ten;
    }
    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
        } else {
            System.out.println("Tuoi khong hop le!");
        }
    }

    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public void setDiemTrungBinh(double diem) {
        if (diem >= 0 && diem <= 10) {
            this.diemTrungBinh = diem;
        } else {
            System.out.println("Diem khong hop le!");
        }
    }
    public String xepLoaiHocLuc() {
        if (diemTrungBinh >= 8) {
            return "Gioi";
        } else if (diemTrungBinh >= 6.5) {
            return "Kha";
        } else if (diemTrungBinh >= 5) {
            return "Trung binh";
        } else {
            return "Yeu";
        }
    }
    public void hienThiThongTin() {
        System.out.println("Ma sinh vien: " + maSinhVien);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Tuoi: " + tuoi);
        System.out.println("Diem trung binh: " + diemTrungBinh);
        System.out.println("Hoc luc: " + xepLoaiHocLuc());
    }
}
public class Bai10_SinhVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" ma sinh vien: ");
        String ma = sc.nextLine();
        System.out.print(" ho ten: ");
        String ten = sc.nextLine();
        System.out.print(" tuoi: ");
        int tuoi = sc.nextInt();
        System.out.print(" diem trung binh: ");
        double diem = sc.nextDouble();
        SinhVien10 sv = new SinhVien10(ma, ten, tuoi, diem);
        System.out.println("\nThong tin sinh vien:");
        sv.hienThiThongTin();
        sc.close();
    }
}
