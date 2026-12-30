class Solution {
    public int largestAltitude(int[] gain) {
        int prefix[]=new int[gain.length+1];
        prefix[0]=0;
        prefix[1]=gain[0];
        int maxi=Integer.MIN_VALUE;
        maxi=Math.max(prefix[0],prefix[1]);
        for(int i=1;i<gain.length;i++){
            prefix[i+1]=prefix[i]+gain[i];
            maxi=Math.max(maxi,prefix[i+1]);
        }
        return maxi;

    }
}