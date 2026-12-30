
import java.util.ArrayList;
import java.util.Scanner;

public class Bai1_ArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> ds = new ArrayList<>();
        System.out.print("so luong phan tu: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print(" so thu " + (i + 1) + ": ");
            int x = sc.nextInt();
            ds.add(x);
        }
        System.out.println("Danh sach :");
        for (int i = 0; i < ds.size(); i++) {
            System.out.println(ds.get(i));
        }
        System.out.println("So luong phan tu: " + ds.size());
        sc.close();
    }
}
