
import java.util.ArrayList;
import java.util.Scanner;

public class Bai2_ArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> ds = new ArrayList<>();
        System.out.print("so luong phan tu: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print(" so thu " + (i + 1) + ": ");
            double x = sc.nextDouble();
            ds.add(x);
        }
        System.out.println("Danh sach:");
        for (int i = 0; i < ds.size(); i++) {
            System.out.println(ds.get(i));
        }
        double tong = 0;
        for (int i = 0; i < ds.size(); i++) {
            tong = tong + ds.get(i);
        }
        System.out.println("Tong = " + tong);
        if (ds.size() > 0) {
            double tbc = tong / ds.size();
            System.out.println("Trung binh cong = " + tbc);
        } else {
            System.out.println("trung binh cong của danh sach");
            sc.close();
        }
    }
}
