class Solution {
    public int singleNumber(int[] nums) {
        int n = nums.length;
        int xorsum = 0;
        int ans = 0;
        for(int i = 0; i<n; i++){
            xorsum = xorsum ^ nums[i];
            ans = xorsum;
        }
        return ans;
    }

    public int calPoints(String[] operations) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'calPoints'");
    }
}
public class SingleNumber {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {4, 1, 2, 1, 2};
        int result = solution.singleNumber(nums);
        System.out.println("The single number is: " + result);
    }
}