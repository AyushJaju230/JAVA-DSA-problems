class Solution {
    public int[] runningSum(int[] nums) {
        int n = nums.length;
        int sum = 0;
        int ans[] = new int[n];
        for(int i = 0; i < n; i++){
            sum = sum + nums[i];
            ans[i] = sum;
        }
        return ans;
    }
}
public class Runningsumof1Darray {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 2, 3, 4};
        int[] result = solution.runningSum(nums);
        System.out.print("Running sum of the array: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
