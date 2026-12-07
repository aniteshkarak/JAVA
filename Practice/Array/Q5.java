// Count even and odd numbers in an array.

package Array;
public class Q5 {
    public static void main (String[] args){
        int [] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int evenCount = 0;
        int oddCount = 0;
        for (int i : arr){
            if (i % 2 == 0){
                evenCount++;
            } else {
                oddCount++;
            }
        }
        System.out.println("The number of even elements in the array is: " + evenCount);
        System.out.println("The number of odd elements in the array is: " + oddCount);

    }
}
