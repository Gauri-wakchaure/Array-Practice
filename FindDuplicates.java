public class FindDuplicates{
    public static void main(String[] args) {
        int Array[] = {1, 1, 2, 3, 4, 4, 5, 5, 6, 8, 9, 9};
        int count = 0;

        for(int i = 0; i < Array.length; i++){
            boolean isDuplicate = false;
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

            if(count >= 1 && isDuplicate == true){
                System.out.print(Array[i] + " ");
            }
        }
    }
}