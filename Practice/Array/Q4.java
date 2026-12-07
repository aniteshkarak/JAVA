// Find the maximum and minimum elements.

package Array;
public class Q4 {
    public static void main(String[] args) {
        int[] arr = {5, 7, 3, 4, 9, 1, 2, 8, 6};
        int max = arr[0];
        int min = arr[0];
        for(int i : arr){
            if (i < max){
                max = i;
            }
            if (i > min){
                min = i;
            }
        }
        System.out.println("The maximum element is: " + max);
        System.out.println("The minimum element is: " + min);
    }
}
