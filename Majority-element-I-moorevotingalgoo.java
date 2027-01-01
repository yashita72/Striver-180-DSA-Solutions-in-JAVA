class MajorityelementImoorevotingalgoo
 {
    public int majorityElement(int[] nums) {
        int count=0;int element=nums[0];
        int actualcount=0;
        for(int i=0;i<nums.length;i++){
            if(element==nums[i]){
                count++;
            }
            else{
                count--;
            }
            if (count==0 && i+1<nums.length){
                element=nums[i+1];
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]==element){
                actualcount++;
            }
        }
        if(actualcount>nums.length/2){
            return element;
        }
        return -1;
    }
}

  
