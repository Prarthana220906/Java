public class price {
    public static  void main(String[] args){
        int [] arr={10,20,30,40,50};
        int left = 0;
        int right = arr.length-1;
        boolean num = false;
        for(int i=0; i<=arr.length; i++){
            while(left<right){
                if ((arr[i]+arr[i+1])==50){
                     num = true;
                } else{
                    num = false;
                }
                left++;
                right--;
            }
        }
        System.out.println(num);
    }
}
