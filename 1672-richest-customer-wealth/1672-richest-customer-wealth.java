class Solution {
    public int maximumWealth(int[][] accounts) {
        int m = accounts.length;
        int n;
        int[] sum = new int[m];
        for(int i=0; i<m; i++){
            int s = 0;
            for(int j=0; j<accounts[i].length; j++){
                s += accounts[i][j];
            }
            sum[i] = s;
        }
        
        int max=sum[0];
        for(int i=0; i<sum.length; i++){
            if(max<sum[i]){
                max=sum[i];
            }
        }
        return max;
    }
}