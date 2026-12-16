class Solution {
    public int[] buildArray(int[] nums) {
        int[] array=new int[nums.length];
        int j=0;
        for(int i=0;i<nums.length;i++){
            array[j]=nums[nums[i]];
            j++;
        }
        return array;
    }
}