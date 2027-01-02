class Solution {
    public int lengthOfLastWord(String s) {
        s = s.trim();
        int count = 0;
        String[] sentence = s.split(" ");
        count = sentence[sentence.length-1].length();
        return count;
    }
}