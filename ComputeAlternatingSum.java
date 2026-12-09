public class ComputeAlternatingSum {
    public int alternatingSum(int[] nums) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0) {
                sum = sum + nums[i];
            } else {
                sum = sum - nums[i];
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 7};
        int result = new ComputeAlternatingSum().alternatingSum(nums);
        System.out.println(result);
    }
}
