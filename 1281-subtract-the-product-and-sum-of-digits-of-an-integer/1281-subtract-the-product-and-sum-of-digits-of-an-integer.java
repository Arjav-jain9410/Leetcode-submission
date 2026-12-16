class Solution {
    public int subtractProductAndSum(int n) {
    int digit,sum=0,pro=1,temp;
    temp=n;
    while(n!=0){
      digit=n%10;
      sum+=digit;
      n/=10;
    }
    while(temp!=0){
        digit=temp%10;
        pro*=digit;
        temp/=10;
    }
    int total=pro-sum;
    return total;
    }
}