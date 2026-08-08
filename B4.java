import java.util.Scanner;

public class B4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap canh a: ");
        double a = sc.nextDouble();

        System.out.print("Nhap canh b: ");
        double b = sc.nextDouble();

        System.out.print("Nhap canh c: ");
        double c = sc.nextDouble();

        // Dieu kien tam giac: tong 2 canh bat ky phai lon hon canh con lai
        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("Day la 3 canh cua mot tam giac");

            if (a == b && b == c) {
                System.out.println("Loai tam giac: Tam giac deu");
            } else if (a == b || a == c || b == c) {
                System.out.println("Loai tam giac: Tam giac can");
            } else if (a * a + b * b == c * c || a * a + c * c == b * b || b * b + c * c == a * a) {
                System.out.println("Loai tam giac: Tam giac vuong");
            } else {
                System.out.println("Loai tam giac: Tam giac thuong");
            }
        } else {
            System.out.println("Day khong phai la 3 canh cua mot tam giac");
        }

        sc.close();
    }
}
