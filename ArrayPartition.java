
import java.util.Arrays;

class Solution {
    public int arrayPairSum(int[] nums) {
        int n = nums.length;
        int sum = 0;
        Arrays.sort(nums);
        for(int i =0; i<n; i=i+2){
            sum = sum + nums[i];
        }
        return sum;
    }
}
public class ArrayPartition {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 4, 3, 2};
        int result = solution.arrayPairSum(nums);
        System.out.println("The maximum sum of pairs is: " + result);
    }
}