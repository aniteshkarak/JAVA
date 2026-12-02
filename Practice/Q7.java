// Reverse a number using a while loop.
import java.util.Scanner;
public class Q7 {
    static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");

        int num = sc.nextInt();
        int reverse = 0;
        while(num != 0){
            reverse = reverse * 10 + num % 10;
            num /=10;
        }
        System.out.println("Reverse: " + reverse);
        sc.close();
    }
}
