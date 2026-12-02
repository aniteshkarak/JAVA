// Print a right-angle triangle star pattern using nested loops.

import java.util.Scanner;
public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter the number of rows: ");

        int ros = sc.nextInt();
        for(int i = 1; i <= ros; i++){
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();
    }
}
