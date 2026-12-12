import java.util.Arrays;
public class Shufflethearray {
    public int[] shuffle(int[] nums, int n) {
        int m = nums.length;
        int j = n;
        int ans[] = new int[2 * n];
        for (int i = 0; i < n; i++) {
            ans[2 * i] = nums[i];
            ans[2 * i + 1] = nums[j];
            j++;
        }
        return ans;
    }
    public static void main(String[] args) {
        Shufflethearray solution = new Shufflethearray();
        int[] nums = {2, 5, 1, 3, 4, 7};
        int n = 3;
        int[] result = solution.shuffle(nums, n);
        System.out.println(Arrays.toString(result));
    }
}
