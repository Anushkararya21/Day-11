import java.util.Scanner;

public class PowerOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
	
	 if (n < 1) {
            System.out.println("Not power of 3");
            return;
        }

        while (n % 3 == 0) {
            n = n / 3;
        }

        if (n == 1)
            System.out.println("Power of 3");
        else
            System.out.println("Not power of 3");
    }
}


