import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Set<List<Integer>> result = new HashSet<>();
        Arrays.sort(nums);

        for (int i = 0; i < n - 2; i++) {
            if ((i > 0) && (nums[i] == nums[i - 1])) {
                continue;
            }
            HashSet<Integer> set = new HashSet<>();
            for (int j = i + 1; j < n; j++) {
                int k = -(nums[i] + nums[j]);
                if (set.contains(k)) {
                    List<Integer> ans = new ArrayList<>();
                    ans.add(nums[i]);
                    ans.add(nums[j]);
                    ans.add(k);
                    Collections.sort(ans);
                    result.add(ans);
                }
                set.add(nums[j]);
            }
        }
        return new ArrayList<>(result);
    }
}