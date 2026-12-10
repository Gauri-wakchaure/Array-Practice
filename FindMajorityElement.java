public class FindMajorityElement{
    public static void main(String[] args) {
        int Array[] = {1, 1, 2, 3, 4, 1, 2, 1, 1};
        int majorityElement = -1;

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
        if(majorityElement != -1){
            System.out.println("Majority Element in the array is : " + majorityElement);
        }else {
            System.out.println("No Majority Elemnet is found in Array");
        }
    }
}