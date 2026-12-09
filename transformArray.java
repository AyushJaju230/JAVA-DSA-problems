
import java.util.Arrays;

public class transformArray {

    public static int[] transformArray(int[] nums) {
        int n = nums.length;
        int ans[] = new int[n];

        for (int i = 0; i < n; i++) {
            if (nums[i] % 2 == 0) {
                ans[i] = 0;
            }
            if (nums[i] % 2 != 0) {
                ans[i] = 1;
            }
        }

        Arrays.sort(ans);
        return ans;
    }

    public static void main(String[] args) {

        int nums[] = {4, 3, 2, 1};

        int result[] = transformArray(nums);

        System.out.println(Arrays.toString(result));
    }
}

