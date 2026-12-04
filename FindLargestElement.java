public class FindLargestElement{
    public static void main(String args[]){
        int Array[] = {13, 23, 54, 95, 21, 90, 34, 43};
        int largest = Integer.MIN_VALUE;

        for(int i = 0; i < Array.length; i++){
            if(Array[i] > largest){
                largest = Array[i];
            }
        }
        System.out.println("Largest Element is : " + largest);
    }
}