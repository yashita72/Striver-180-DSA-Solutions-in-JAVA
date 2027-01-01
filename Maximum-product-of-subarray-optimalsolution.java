class Solution {
    public int maxProduct(int[] nums) {
        int prefixmax=Integer.MIN_VALUE;
        int prefixprod=1;
        int suffixmax=Integer.MIN_VALUE;
        int suffixprod=1;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(prefixprod==0){prefixprod=1;}
            if(suffixprod==0){suffixprod=1;}
            prefixprod*=nums[i];
            suffixprod*=nums[n-i-1];
            if(prefixprod>prefixmax){
                prefixmax=prefixprod;
            }
            if(suffixprod>suffixmax){
                suffixmax=suffixprod;
            }
        }
        return Math.max(prefixmax,suffixmax);
 
    }
} 
