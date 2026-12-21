class Solution {
    public int largestAltitude(int[] gain) {
        int maxAlt =0;
        int currAlt =0;
        for(int climb : gain){
            currAlt += climb;
            if(currAlt > maxAlt){
                maxAlt = currAlt;
            } 
        }
        return maxAlt;
    }
}