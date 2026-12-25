class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int result = numBottles;
        while(numBottles >= numExchange){
            int full = numBottles/numExchange;
            numBottles =  full + (numBottles % numExchange);

            result += full;

        }
        return result;
    }
}