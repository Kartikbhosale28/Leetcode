class Solution {
    public int subarraySum(int[] nums, int k) {
        int prefix[]= new int[nums.length+1];
        prefix[0]=0;
        int cnt=0;
        for(int i=0;i<nums.length;i++){
            prefix[i+1]=prefix[i]+nums[i];
        }
        for(int i=1;i<prefix.length;i++){
           
           for(int j=i;j<prefix.length;j++){
               int sum=0;
               sum=prefix[j]-prefix[i-1];
               if(sum==k){
                   cnt++;
               }
           }
        }
        return cnt;
    }
}