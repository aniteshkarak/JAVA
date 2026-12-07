// Find the second-largest element in an array.

package Array;
public class Q8 {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        int largest = arr[0];
        int secondLargest = arr[0];

        for (int i : arr){
            if (i > largest){
                secondLargest = largest;
                largest = i;
            }
            else if (i > secondLargest && i != largest){
                secondLargest = i;
            }
        }
        System.out.println("The second largest element is: " + secondLargest);
    }
}