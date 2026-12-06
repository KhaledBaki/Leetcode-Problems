class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] output = new int[nums.length];
        for (int i = 0; i < nums.length; i++){
            int smaller = 0;
            int term = nums[i];
            for (int j = 0; j < nums.length; j++){
                if(nums[j] < term){
                    smaller++;
                }
            }
            output[i] = smaller;
        }
        return output;
    }
}
