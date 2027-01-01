import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> list=new ArrayList<>();
        int element1=Integer.MIN_VALUE;
        int element2=Integer.MIN_VALUE;
        int count1=0;
        int count2=0;
        int actualcount1=0;
        int actualcount2=0;
        for(int i=0;i<nums.length;i++){
            if(count1==0 && nums[i]!=element2){
                count1=1;
                element1=nums[i];
            }
            else if(count2==0 && nums[i]!=element1){
                count2=1;
                element2=nums[i];
            }
            else if (element1==nums[i]){
                count1++;
                }
            else if (element2==nums[i]){
                count2++;
            }
            else{
                count2--;
                count1--;
            }
        }
            for(int i=0;i<nums.length;i++){
                if(element1==nums[i]){
                    actualcount1++;
                }
                else if (element2==nums[i]){
                    actualcount2++;
                }
            }
            if(actualcount1>nums.length/3){
                list.add(element1);
            }
            if(actualcount2>nums.length/3){
                list.add(element2);
            }

    
        
        return list;
    }
}

  
