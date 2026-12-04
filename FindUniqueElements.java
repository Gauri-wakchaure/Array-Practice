public class FindUniqueElements{
    public static void main(String[] args) {
        int Array[] = {1, 2, 2, 3, 4, 4, 5, 5, 6};

        for(int i = 0; i < Array.length; i++){
            boolean isDuplicate = false;
            int count = 1;
            for(int j = 0; j < Array.length; j++){
                if(Array[i] == Array[j] && i != j){
                    count++;
                }
            }

            for(int j = 0; j < i; j++){
                if(Array[i] == Array[j]){
                    isDuplicate = true;
                }
            }

            if(count == 1 && isDuplicate == false){
                System.out.print(Array[i] + " ");
            }
        }
    }
}