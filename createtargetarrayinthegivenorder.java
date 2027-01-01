import java.util.ArrayList;
class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        int n = nums.length;
        ArrayList<Integer> ans = new ArrayList<>();
        int arr[] = new int[n];
        for(int i = 0; i<n; i++){
            int value = nums[i];
            int position = index[i];
            ans.add(position , value);
        }
        for(int i = 0; i<n; i++){
            arr[i] = ans.get(i);
        }
        return arr;
    }

    public int calPoints(String[] operations) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'calPoints'");
    }
}
public class createtargetarrayinthegivenorder {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {0, 1, 2, 3, 4};
        int[] index = {0, 1, 2, 2, 1};
        int[] result = solution.createTargetArray(nums, index);
        System.out.print("Target array: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
