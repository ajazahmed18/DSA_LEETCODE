
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int sum=0;
        int curr=0;
        for(int x:nums){
            if(x==1){
                curr++;
                sum=Math.max(sum,curr);
            }
            else{
                curr=0;
            }
        }
return sum;
    }
}
