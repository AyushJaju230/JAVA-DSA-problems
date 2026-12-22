class Solution {
    public int searchInsert(int[] nums, int target) {
        int n = nums.length;
        int start = 0;
        int end = n-1;
        int mid = (start + end)/2;
        int ans = -1;
        while(start <= end){
            if(target > nums[mid]){
                start = mid + 1;
            }
            if(target == nums[mid]){
                ans = mid;
                break;
            }
            if(target < nums[mid]){
                end = mid - 1;
            }
            mid = (start + end)/2;
        }
        return ans == -1 ? start : ans;
    }
}
public class searchinsertpositiontakeuforward {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 3, 5, 6};
        int target = 5;
        int result = solution.searchInsert(nums, target);
        System.out.println("Insert position of target " + target + ": " + result);
    }
}