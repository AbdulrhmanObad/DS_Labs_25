package Arrays;

import java.util.Scanner;

public class Arrayss {

    Scanner input = new Scanner(System.in);

    public void traversal(int []arr){
        System.out.println("The element are: ");
        for (int i = 0; i < arr.length; i++){
            System.out.println("Index ["+i+"] = " + arr[i]);
        }
    }

    public void traversal2(int []arr){
        System.out.println("The element are: ");
        for (int e:arr){
            System.out.println(e);
        }
    }

    public void reverseTraversal(int []arr){
        System.out.println("The element are: ");
        for (int i = arr.length-1; i >= 0; i--){
            System.out.println("Index ["+i+"] = " + arr[i]);
        }
    }

    public void input(int []arr){
        System.out.println("Enter " +arr.length+ " number:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = input.nextInt();
        }
    }

    public void update(int[] arr,int index,int nvalue){
        if (index < 0 || index >= arr.length) {
            IO.println("index not found");
        } else arr[index] = nvalue;
    }

    public void delete(int[] arr,int index){
        if (index < 0 || index >= arr.length) {
            IO.println("index not found");
        } else arr[index] = 0;
    }

    public int LinearSearch(int[] arr, int svalue){
        for (int i = 0; i < arr.length; i++) {
            if (svalue == arr[i]){
                return i;
            }
        }
        return -1;
    }
//
    public int BinarySearch(int[] arr,int findex, int lindex, int svalue){
        while (findex <= lindex){
            int mid = (findex+lindex)/2;
            if (svalue == arr[mid]){
                return mid;
            }
            if (svalue > arr[mid]){
                findex= mid+1;
            }
            if (svalue < arr[mid]){
                lindex= mid-1;
            }
        }
        return -1;
    }
}
