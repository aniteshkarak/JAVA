// Create an integer array and print all elements.

package Array;

public class Q1 {
    public static void main(String[] args){
        int[] arr= {1, 2, 3, 4, 5};

        System.out.print("Elements of the array are: ");
        // for(int i =0; i < arr.length; i++){
        //     System.out.print(arr[i] + " ");
        // }
        for(int i : arr){
            System.out.print(i + " ");
        }

    }
    
}
