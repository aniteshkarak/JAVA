// Take your full name as input and print its length.

package Array;
import java.util.Scanner;
public class Q9 {
    public static void main(String[] args){
        System.out.print("Enter your full name: ");
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();

        System.out.println("The length of your full name is: " + name.length());

        sc.close();
    }
}
