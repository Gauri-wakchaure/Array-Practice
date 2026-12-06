public class FindMajorityElement{
    public static void main(String[] args) {
        int Array[] = {1, 1, 2, 3, 4, 1, 2, 6, 1, 2, 3};
        int majorityElement = 0;

        for(int i = 0; i < Array.length; i++){
            int count = 0;
            for(int j = 0; j < Array.length; j++){
                if(Array[i] == Array[j]){
                    count++;
                }
            }

            if(count > Array.length / 2){
                majorityElement = Array[i];
                break;
            }    
        }
        System.out.println("Majority Element is : " + majorityElement);
    }
}