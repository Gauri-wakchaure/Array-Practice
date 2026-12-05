public class MoveZeroestoEnd{
    public static void main(String[] args) {
        int Array[] = {1, 0, 1, 0, 0, 2, 0, 3, 0, 4};
        int first = 0;
        int next = Array.length-1;
        int temp = 0;

        while (first < next) {
            if(Array[first] != 0){
                first++;
            } else if(Array[next] == 0){
                next--;
            } else{
                temp = Array[next];
                Array[next] = Array[first];
                Array[first] = temp;
                first++;
                next--;
            }        
        }

        for(int i = 0; i < Array.length; i++){
            System.out.print(Array[i] + " ");
        }
    }
}