// Reverse an array.

package Array;
public class Q7 {
    public static void main(String[] args){
        int [] arr = {1, 2, 3, 4, 5};
        System.out.print("Elements of the array are: ");
        for(int i : arr){
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.print("Elements of the array in reverse order are: ");

        for (int i = arr.length - 1; i >= 0; i--){
            System.out.print(arr[i] + " ");
        }
    }
}
