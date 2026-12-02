// Find the factorial of a number.

import java.util.Scanner;
public class six_Q {
    static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");

        int num = sc.nextInt();

        for (int i = num-1; i>=1; i--){
            num *= i;
        }
        System.out.println("Factorial: " + num);
        sc.close();
    }
}
