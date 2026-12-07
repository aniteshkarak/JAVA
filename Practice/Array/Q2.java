// ake 5 numbers from the user and print them.

package Array;
import java.util.Scanner;
public class Q2 {
    public static void main (String[] args){
        System.out.println("Enter 5 numbers: ");
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("The numbers are: ");
        for(int i : arr){
            System.out.print(i + " ");
        }
        sc.close();
    }
    
}
