class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int n) {
        int num = n;
        int sum = 0;
       while ( num>0){
            int curr = num%10;
            sum += curr;
            num/=10;
        }
        if(n%sum==0) return sum;
        return -1;
  
    }
}