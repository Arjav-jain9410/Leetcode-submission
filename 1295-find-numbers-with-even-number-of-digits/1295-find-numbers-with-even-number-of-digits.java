class Solution {
    public int findNumbers(int[] nums) {
        int digit,even=0;
        for(int num:nums){
            digit=(int)Math.log10(num)+1;
            if(digit%2==0){
                even++;
            }
        }
        return even;
    }
}