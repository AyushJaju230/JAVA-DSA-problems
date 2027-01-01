public class Solution {
    public int sumOfSquares(int[] nums) {
        int n = nums.length;
        int value= 0;
        int sum = 0;
        for(int i = 1; i <= n; i++){
            if(n % i == 0){
                value = (nums[i-1]*nums[i-1]);
                sum = sum + value; 
            }
        }
        return sum;
    }

    int calPoints(String[] operations) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
class SumOfSquares {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 2, 3, 4};
        int result = solution.sumOfSquares(nums);
        System.out.println("Sum of squares of divisors: " + result);
    }
}
