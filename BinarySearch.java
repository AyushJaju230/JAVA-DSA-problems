class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int s = 0;
        int e = n-1;
        int ans = -1;
        int mid = (s+e)/2;
        while(s <= e){
            if(target == nums[mid]){
                ans = mid;
                break;
            }
            else if(target > nums[mid]){
                s = mid +1;
            }
            else{
                e = mid -1;
            }
            mid = (s+e)/2;
        }
        return ans;
    }
}
public class BinarySearch {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 2, 3, 4, 5};
        int target = 3;
        int result = solution.search(nums, target);
        System.out.println("Index of target " + target + ": " + result);
    }
}