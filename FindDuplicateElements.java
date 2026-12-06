public class FindDuplicateElements{
    public static void main(String[] args) {
        int Array[]  = {1, 2, 3, 1, 2, 4, 5, 2, 1};
    
        for(int i = 0; i < Array.length; i++){
            int count = 0;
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

           if(count >= 1 && isDuplicate == false){
            System.out.print(Array[i] + " ");
           }
        }
    }
}