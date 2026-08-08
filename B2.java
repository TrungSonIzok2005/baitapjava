import java.util.Scanner;

public class B2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap n: ");
        int n = sc.nextInt();

        double s = 0;

        // Cong lan luot: 1/1 + 1/2 + ... + 1/n
        for (int i = 1; i <= n; i++) {
            s += 1.0 / i;
        }

        System.out.println("Tong nghich dao = " + s);
        sc.close();
    }
}
