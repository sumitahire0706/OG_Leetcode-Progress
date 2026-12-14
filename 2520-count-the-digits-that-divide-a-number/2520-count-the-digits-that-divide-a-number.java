class Solution {
    public int countDigits(int num) {
        int dig,count=0,temp=num;
        while(num!=0){
            dig=num%10;
            if(temp%dig==0){
                count++;
            }
            num = num/10;
        }
        return count;
        
    }
}