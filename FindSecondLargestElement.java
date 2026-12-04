public class FindSecondLargestElement{
    public static void main(String[] args) {
       int Array[] = {13, 23, 54, 21, 10, 7, 90, 34, 43, 32};
       int largest = Integer.MIN_VALUE;
       int second_Largest = Integer.MIN_VALUE;
       
       for(int i = 0; i < Array.length; i++){
        if(largest < Array[i]){
            second_Largest = largest;
            largest = Array[i];
        }

        if(second_Largest < Array[i] && Array[i] != largest){
            second_Largest = Array[i];
        }
       }
       System.out.println("Second Largest Element is : " + second_Largest);
    }
}