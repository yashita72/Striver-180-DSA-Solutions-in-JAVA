class Solution {
    public int maxSubArray(int[] nums) {
        int max_sum=Integer.MIN_VALUE;
        int sum=0;
        int endsub=-1;
        int startsub=-1;
        int start=-1;

        for(int i =0;i<nums.length;i++){
            if(sum==0){start=i;}
            sum+=nums[i];
            if(sum>max_sum){
                max_sum=sum;
                endsub=i;
                startsub=start;
            }
            if(sum<0){
                sum=0;
            }
        }
            for(int i=startsub;i<=endsub;i++){
                System.out.println(nums[i]);
            }
        return max_sum;
        
        
    }
}