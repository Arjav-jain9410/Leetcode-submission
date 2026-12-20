class Solution {
    public int findNumbers(int[] nums) {
        int count,digit,even=0;
        for(int i=0;i<nums.length;i++){
            count=0;
            digit=nums[i];
            while(digit!=0){
                count++;
                digit/=10;
            }
            if(count%2==0){
                even++;
            }
        }
        return even;
    }
}