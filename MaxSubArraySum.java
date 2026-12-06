public class MaxSubArraySum{
    public static void main(String[] args) {
        int Array[] = {1, 2, 23, 23, 9};
        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for(int i = 0; i < Array.length; i++){
            currentSum = currentSum + Array[i];
            if(currentSum < Array[i]){
                currentSum = Array[i];
            }

            if(currentSum > maxSum){
                maxSum = currentSum;
            }
        }
        System.out.println("Max Sum is : " + maxSum);
    }
}