public class primenum {
    public static void main(String[] args){
        int num = 19;
        int isPrime = 1; 

         if(num<=1){
        isPrime= 0;
        }
        else{
            for(int i=2; i<=num/2; i++){
                if(num%i==0){
                  isPrime = 0;
                  break;
                }
            }
        }

        switch(isPrime){
            case 1:
                System.out.println(num + " is a prime number");
                break;
            case 0:
                System.out.println(num + " is not a prime number");
                break;
            default:
                System.out.println("Invalid number");
        }
        
   }
}
