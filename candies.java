import java.util.Scanner;

public class candies {
    public static void main(String[] args) {
          Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();  
        for (int i = 0; i < t; i++) {
            int n = scanner.nextInt(); 
            int additional = (3 - (n % 3)) % 3;
            System.out.println(additional);
        }
        scanner.close();
    }
}
