package Arrays;


public class Main {
    static void main() {


        int[] numbers = {1,2,3,4,5};
//        int[] numbers2 = new int[5];

        Arrayss arr = new Arrayss();
//        arr.traversal(numbers);
//        arr.reverseTraversal(numbers);
//        arr.input(numbers2);

//        arr.update(numbers,5,10);
//        arr.delete(numbers,3);

//        IO.println(arr.LinearSearch(numbers,1));

        IO.println(arr.BinarySearch(numbers,0,numbers.length-1,4));

//        arr.traversal(numbers);
    }

}
