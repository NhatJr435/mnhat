
import java.util.Scanner;

public class bai4 {
    String ten;
    double diemToan;
    double diemHoa;
    public bai4(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }
    public double tinhDiemTB() {
        return (diemToan + diemHoa) / 2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" ten sinh vien: ");
        String ten = sc.nextLine();
        System.out.print("diem Toan: ");
        double toan = sc.nextDouble();
        System.out.print(" diem Hoa: ");
        double hoa = sc.nextDouble();
        bai4 sv = new bai4(ten, toan, hoa);
        System.out.println("\nTen sinh vien: " + sv.ten);
        System.out.println("Diem trung binh: " + sv.tinhDiemTB());
        sc.close();
    }
}
