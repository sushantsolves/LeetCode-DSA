class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        if(target>=letters[letters.length-1]){
            return letters[0];
        }

        int high = letters.length-1;
        int low = 0;
        int mid = 0;

        while(low<=high){
            mid= (int)(low+(high-low)/2);
            if(target<letters[mid]){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return letters[low % (letters.length)];
    }
}