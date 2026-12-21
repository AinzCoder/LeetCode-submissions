class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] ans = new int[n];
        for(int[] booking : bookings){
            int first = booking[0] - 1;
            int last = booking[1] - 1;
            int seat = booking[2];

            ans[first] += seat;
            if(last + 1 < n){
                ans[last + 1] -= seat;
            }
        }
        for(int i=1;i<n;i++){
            ans[i] = ans[i] + ans[i-1];
        }
        return ans;
    }
}