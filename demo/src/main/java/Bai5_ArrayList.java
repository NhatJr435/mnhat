
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Bai5_ArrayList {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> ds = new ArrayList<>();
    public static void nhap() {

        System.out.print(" so luong ho ten: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print(" ho ten thu " + (i + 1) + ": ");
            String ten = sc.nextLine();
            ds.add(ten);
        }
    }

    public static void xuat() {

        if (ds.size() == 0) {
            System.out.println("Danh sach rong!");
        } else {
            for (int i = 0; i < ds.size(); i++) {
                System.out.println((i + 1) + ". " + ds.get(i));
            }
        }
    }
    public static void ngaunhien() {
        Collections.shuffle(ds);
        System.out.println("Danh sach ngau nhien:");
        xuat();
    }
    public static void sapxep() {
        Collections.sort(ds);
        Collections.reverse(ds);
        System.out.println("Danh sach giam dan:");
        xuat();
    }
    public static void xoa() {
        System.out.print(" ho ten can xoa: ");
        String tenXoa = sc.nextLine();
        boolean timThay = false;
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).equalsIgnoreCase(tenXoa)) {
                ds.remove(i);
                timThay = true;
                break;
            }
        }

        if (timThay) {
            System.out.println("Da xoa thanh cong!");
        } else {
            System.out.println("Khong tim thay ho ten!");
        }
    }
    public static void menu() {
        int chon;
        do {
            System.out.println("\n MENU ");
            System.out.println("1. Nhap danh sach ho ten");
            System.out.println("2. Xuat danh sach vua nhap");
            System.out.println("3. Xuat danh sach ngau nhien");
            System.out.println("4. Sap xep giam dan");
            System.out.println("5. Tim va xoa ho ten");
            System.out.println("6. Ket thuc");
            System.out.print("Nhap lua chon: ");
            chon = sc.nextInt();
            sc.nextLine();
            switch (chon) {
                case 1:
                    nhap();
                    break;
                case 2:
                    xuat();
                    break;
                case 3:
                    ngaunhien();
                    break;
                case 4:
                    sapxep();
                    break;
                case 5:
                    xoa();
                    break;
                case 6:
                    System.out.println("Ket thuc chuong trinh!");
                    break;
                default:
                    System.out.println(" chon khong hop le!");
            }

        } while (chon != 6);
    }

    public static void main(String[] args) {

        menu();

    }
}
