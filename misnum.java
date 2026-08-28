public class misnum {
    public static void main(String[]args){
        int [] arr = {2,3,4,5,7,8,9};
        int n = arr.length;
        for (int i=0; i<=n-1; i++){
            if(arr[i]!=i+2){
                System.out.println("The missing number is: " + (i+2));
                break;
            }
        }

    }
}
