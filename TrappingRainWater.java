public class TrappingRainWater{
    public static void main(String[] args) {
        int Array[] = {4, 2, 0, 3, 2, 5, 4, 3, 2};
        int totalWater = 0;

        for(int i = 0; i < Array.length; i++){
            int leftMaxheight = 0;
            int rightMaxheight = 0;
           for(int j = 0; j <= i; j++){
            if(leftMaxheight < Array[j]){
                leftMaxheight = Array[j];
            }
           }
          for(int j = i; j < Array.length; j++){
              if(rightMaxheight < Array[j]){
                rightMaxheight = Array[j];
            }
          }

          int water = Math.min(leftMaxheight, rightMaxheight)-Array[i];

          totalWater = totalWater + water;
        }
        System.out.println("Total Water : " + totalWater);
    }
}