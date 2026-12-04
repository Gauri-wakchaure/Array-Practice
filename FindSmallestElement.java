public class FindSmallestElement{

    public static void main(String args[]){
        int Array[] = {13, 23, 54, 21, 10, 7, 90, 34, 43, 32};
        int smallest = Integer.MAX_VALUE;

        for(int i = 0; i < Array.length; i++){
            if(Array[i] < smallest){
                smallest = Array[i];
            }
        }
        System.out.println("Smallest Element is : " + smallest);
    }
}