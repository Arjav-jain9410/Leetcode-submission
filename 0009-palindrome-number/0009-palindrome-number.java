class Solution {
    public boolean isPalindrome(int x) {
        int sum=0,digit,n;
        n=x;
        if(x<0){
            return false;
        }
        while(x!=0){
            digit=x%10;
            sum=sum*10+digit;
            x/=10;
        }
        return(sum==n);
        
    }
}