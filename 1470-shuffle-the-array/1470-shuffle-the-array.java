class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] array=new int[nums.length];
        int j=0;
        int len=nums.length;
        for(int i=0;i<len/2;i++){
            array[j]=nums[i];
            j+=2;
        }
        int k=1;
        for(int i=len/2;i<len;i++){
            array[k]=nums[i];
            k+=2;
        }
        return array;
    }
}