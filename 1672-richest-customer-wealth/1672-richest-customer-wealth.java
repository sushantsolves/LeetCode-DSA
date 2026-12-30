class Solution {
    public int maximumWealth(int[][] accounts) {
        int m = accounts.length;
        int n = accounts[0].length;
        int high = 0;
        int sum = 0;
        for(int i=0; i<m; i++){
            sum = 0;
            for(int j : accounts[i]){
                sum += j;
            }
            if(high<sum){
                high = sum;
            }
        }
        return high;

    }
}