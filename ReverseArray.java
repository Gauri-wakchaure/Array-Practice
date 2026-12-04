public class ReverseArray{
    public static void main(String[] args) {
        int Array[] = {13, 23, 54, 21, 10, 7, 90, 34, 43, 32};
        int temp = 0;
        int first = 0;
        int last = Array.length-1;

        while(first < last){
            temp = Array[last];
            Array[last] = Array[first];
            Array[first] = temp;
            first++;
            last--;
        }

        for(int i = 0; i < Array.length; i++){
            System.out.print(Array[i] + " ");
        }
    }
}