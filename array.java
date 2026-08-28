public class array{
    public static void main(String[]args){
        //initializing array with contiguous elements
        int[] arr = {10,20,30,40,50};

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("Sum of array elements: " + sum); // for loop

        for (int num : arr){
            sum+=num;
        }
        System.out.println("Sum of array elements: " + sum); // for each loop

        //Average of array elements
        double average = sum/arr.length;
        System.out.println("Average of array elements: " + average);

        //traversing array using for loop
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        //traversing array using for each loop
        for( int i : arr) {
            System.out.println(i);
        }
    }
}