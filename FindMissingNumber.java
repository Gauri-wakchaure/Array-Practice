public class FindMissingNumber{
    public static void main(String args[]){
        int Array[] = {1, 2, 4, 5};
        int n = 5;
        int sum = 0;
        int expSum = n*(n+1)/2;

        for(int i = 0; i < Array.length; i++){
            sum = sum + Array[i];
        }

        int missingNumber = expSum - sum;
        System.out.println("Missing Number is : " +  missingNumber);
    }
}