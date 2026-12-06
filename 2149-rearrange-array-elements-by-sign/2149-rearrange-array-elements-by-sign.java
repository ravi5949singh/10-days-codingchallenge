class Solution {
    public int[] rearrangeArray(int[] nums) {
        int result[] = new int[nums.length];
        int posindx = 0;
        int negindx = 1;
        for(int val : nums){
            if(val>0){
                result[posindx] = val;
                posindx+=2;
            }else{
                result[negindx] = val;
                negindx+=2;
            }

        }
        return result;
    }
}