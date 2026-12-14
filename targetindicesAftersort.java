import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class targetindicesAftersort {
    public List<Integer> targetIndices(int[] nums, int target) {
        List<Integer> ans = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        for(int i = 0; i<n; i++){
            if(target == nums[i]){
                ans.add(i);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        targetindicesAftersort solution = new targetindicesAftersort();
        int[] nums = {1, 2, 5, 2, 3};
        int target = 2;
        List<Integer> result = solution.targetIndices(nums, target);
        System.out.println("Target indices after sorting: " + result);
    }
}