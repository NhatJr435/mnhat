
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Bai4_ArrayList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> ds = new ArrayList<>();
        System.out.print("so luong phan tu: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print(" so thu " + (i + 1) + ": ");
            ds.add(sc.nextInt());
        }
        Collections.sort(ds);
        System.out.println("Danh sach tang dan: " + ds);
        Collections.reverse(ds);
        System.out.println("Danh sach giam dan: " + ds);
        sc.close();
    }
}
