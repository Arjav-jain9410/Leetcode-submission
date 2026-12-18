class Solution {
    public int[] getConcatenation(int[] nums) {
        int len=nums.length;
        int[] array=new int[len*2];
        for(int i=0;i<len;i++){
            array[i]=nums[i];
        }
        int j=0;
        for(int i=len;i<len*2;i++){
            array[i]=nums[j];
            j++;
        }
        return array;
    }
}