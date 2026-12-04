public class CheckSortedArray{
    public static void main(String[] args) {
        int Array[] = {10, 60, 20, 30, 40, 50};
        boolean sorted = true;

        for(int i = 0; i < Array.length-1; i++){
            if(Array[i] > Array[i+1]){
               sorted = false;
            }
        }

        if(sorted == false){
            System.out.println("Array is UnSorted");
        }else{
            System.out.println("Array is Sorted");
        }
    }
}