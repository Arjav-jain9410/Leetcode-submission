class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int len=nums.length;
        int[] array=new int[len];
        int count;
        for(int i=0;i<len;i++){
            count=0;
            for(int j=0;j<len;j++){
                if(nums[i]>nums[j]){
                    count++;
                }
                array[i]=count;
            }
        }
        return array;
    }
}