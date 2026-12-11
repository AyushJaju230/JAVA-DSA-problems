class Solution {
    public int minElement(int[] nums) {
        int n = nums.length;
        int min = nums[0];
        
        for(int i = 0; i<n; i++){
        int temp = nums[i];
        int sum = 0;

        while(temp != 0){
            int k = temp % 10;
            sum = sum + k;
            temp = temp/10;
        }

            if(sum < min){
                min = sum;
            }
        }
        return min;
    }
}
public class main {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {123, 456, 789};
        int result = solution.minElement(nums);
        System.out.println("Minimum element based on digit sum: " + result);
    }
}