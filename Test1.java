import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap n: ");
        int n = sc.nextInt();

        int s = 0;

        for (int i = 2; i <= n; i += 2) {
            s += i;
        }

        System.out.println("Tong cac so chan = " + s);
        sc.close();
    }
}