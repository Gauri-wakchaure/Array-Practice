public class CountEvenOdd{
    public static void main(String[] args) {
       int Array[] = {13, 23, 54, 21, 10, 7, 90, 34, 43, 32};
       int countEven = 0;
       int countOdd = 0;

       for(int i = 0; i < Array.length; i++){
           if(Array[i] % 2 == 0){
            countEven++;
           }else{
            countOdd++;
           }
       }
       System.out.println("Even count : " + countEven);
       System.out.println("Odd count : " + countOdd);
    }
}