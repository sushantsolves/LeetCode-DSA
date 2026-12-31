class Solution {
    public int findPos(int[] arr, int t, boolean f){
            int low = 0;
            int high = arr.length-1;
            int mid=0;
            int ans = -1;
            while(low<=high){
                mid = low+(high-low)/2;
                if(arr[mid]==t){
                    ans = mid;
                    if(f){
                        high = mid-1;
                    }else{
                        low = mid+1;
                    }
                }
                else if(arr[mid]<t){
                    low=mid+1;
                }
                else{
                    high = mid-1;
                }
            }

            return ans;
        }



    public int[] searchRange(int[] nums, int target) {
        int first = findPos(nums,target,true);
        int last = findPos(nums,target,false);
        return new int[]{first, last};
    }
}