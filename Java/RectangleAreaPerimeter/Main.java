
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int l = sc.nextInt();
        int w = sc.nextInt();

        int a = l * w;
        int p = 2 * (l + w);

        System.out.print(a + " " + p);
    }
}

