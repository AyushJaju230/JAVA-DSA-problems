
import java.util.Arrays;

public class TwoSneakyNumbers {
    public int[] getSneakyNumbers(int[] nums) {
        Arrays.sort(nums);

        int[] ans = new int[2];
        int count = 0;
        for (int i = 1; i < nums.length && count < 2; i++) {
            if (nums[i] == nums[i - 1]) {
                ans[count++] = nums[i];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 2, 4, 5, 5};
        int[] result = new TwoSneakyNumbers().getSneakyNumbers(nums);
        System.out.println(Arrays.toString(result));
    }
}