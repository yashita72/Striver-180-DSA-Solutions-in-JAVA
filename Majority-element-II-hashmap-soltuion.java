import java.util.*;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
      HashMap<Integer,Integer> frequency=new HashMap<>();
      List<Integer> result=new ArrayList<>();
      for(int i=0;i<nums.length;i++){
        frequency.put(nums[i],frequency.getOrDefault(nums[i],0)+1);
        if(frequency.getOrDefault(nums[i],0)>nums.length/3&& !result.contains(nums[i])){
            result.add(nums[i]);
        }
      }  
      return result;

        
    }
}
/*or class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer, Integer> frequency = new HashMap<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            frequency.put(nums[i], frequency.getOrDefault(nums[i], 0) + 1);
        }

        for (int key : frequency.keySet()) {
            if (frequency.get(key) > nums.length / 3) {
                result.add(key);
            }
        }

        return result;
    }
}
*/