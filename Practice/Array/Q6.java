// Search an element using Linear Search.

package Array;
public class Q6 {
    public static void main(String[] args) {
        int[] arr = {5, 7, 3, 4, 9, 1, 2, 8, 6};
        int target = 4;
        boolean found = false;
        for(int i : arr){
            if (i == target){
                found = true;
                break;
            }
        }
        if(found){
            System.out.println("Element " + target + " is found in the array.");
        } else {
            System.out.println("Element " + target + " is not found in the array.");
        }
    }
}
