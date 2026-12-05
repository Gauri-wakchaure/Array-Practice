public class FindMaxEvenandMaxOdd{
   public static void main(String[] args) {
       
       int Array[] = {12, 23, 45, 35, 34, 100, 78, 97, 91, 27};
       int maxEven = 0;
       int maxOdd = 0;

       for(int i = 0; i < Array.length; i++){
        if(Array[i] % 2 == 0 && Array[i] > maxEven){
            maxEven = Array[i];
            
        }
       }
       for(int j= 0; j< Array.length; j++){
        if(Array[j]% 2 !=0 && Array[j]> maxOdd){
            maxOdd =  Array[j];
            
        }
       }
    
       System.out.println(maxEven);
       System.out.println(maxOdd);
            
   }
}