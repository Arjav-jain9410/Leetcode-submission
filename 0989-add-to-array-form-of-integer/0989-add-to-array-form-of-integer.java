class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
      List<Integer> list=new ArrayList<>();
      int i=num.length-1;
      int carry=0;
      while(i>=0||k>0||carry>0){
        int value=0;
        if(i>=0){
            value=num[i];
        }
        int last=k%10;
        int sum=value+last+carry;
        int digit=sum%10;
        carry=sum/10;
        list.add(digit);
        i--;
        k/=10;
      }  
      if(carry>0){
        list.add(carry);
      }
      Collections.reverse(list);
      return list;
    }
}