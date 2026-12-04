public class SumofArray{
    public static void main(String[] args) {
        int Array[] = {10, 20, 30, 40, 50};
        int sum = 0;

        for(int i = 0; i < Array.length; i++){
            sum = sum + Array[i];
        }

        System.out.println("Sum of Array elements is : " + sum);
    }
}