
import java.util.ArrayList;
import java.util.Scanner;

public class Bai3_ArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> dsSinhVien = new ArrayList<>();
        System.out.print(" so luong sinh vien: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print(" ho ten sinh vien thu " + (i + 1) + ": ");
            String hoTen = sc.nextLine();
            dsSinhVien.add(hoTen);
        }
        System.out.println("\nDanh sach sinh vien:");

        for (int i = 0; i < dsSinhVien.size(); i++) {
            System.out.println((i + 1) + ". " + dsSinhVien.get(i));
        }
        System.out.println("Tong so sinh vien: " + dsSinhVien.size());
        sc.close();
    }
}
