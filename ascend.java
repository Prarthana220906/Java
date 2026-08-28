public class ascend {
    public static void main(String[]args){
        int [] arr = {50,10,20,30,40};
        int n = arr.length;
        boolean num = true;
        for (int i=0; i<=n-1; i++){
            for(int j=i+1; j<= n-1; j++){
                if(arr[i]>arr[j]){
                    num= false;
                    break;
                }
            }
        }
        System.out.println(num); 


    }
}

