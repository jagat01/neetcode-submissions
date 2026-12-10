class Solution {
    public int[] getConcatenation(int[] nums) {
        int newSize = nums.length*2;
        int ans[] = new int[newSize];
        for(int i=0;i<newSize;i++){
            ans[i] = nums[i % nums.length];
        }
        return ans;
    }
}