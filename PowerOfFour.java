import java.util.Scanner;

public class PowerOfFour {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
	
	 if (n < 1) {
            System.out.println("Not power of 4");
            return;
        }

        while (n % 4 == 0) {
            n = n / 4;
        }

        if (n == 1)
            System.out.println("Power of 4");
        else
            System.out.println("Not power of 4");
    }
}


