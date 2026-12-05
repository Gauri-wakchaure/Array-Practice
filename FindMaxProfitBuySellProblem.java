public class FindMaxProfitBuySellProblem{
    public static void main(String args[]){
        int Array[] = {7,1,5,3,6,7,4};
        int minBuyingPrice = Array[0];
        int maxProfit = 0;
        int profit = 0;

        for(int i = 0; i < Array.length; i++){
            profit = Array[i] - minBuyingPrice;
            if(profit > maxProfit){
                maxProfit = profit;
            }

            if(Array[i] < minBuyingPrice){
                minBuyingPrice = Array[i];
            }
        }

        System.out.println("MaxProfit is : " + maxProfit);



    }
}