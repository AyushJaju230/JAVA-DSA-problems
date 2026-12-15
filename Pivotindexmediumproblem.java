class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int n = nums.length;
        int ans[] = new int[n];
        int index = 0;
        for(int i = 0; i<n; i++){
            if(nums[i] < pivot){
                ans[index] = nums[i];
                index++;
            }
        }
        for(int i = 0; i<n; i++){
             if(nums[i] == pivot){
                ans[index] = pivot;
                index++;
            }
        }
        for(int i = 0; i<n; i++){
             if(nums[i] > pivot){
                ans[index] = nums[i];
                index++;
            }
        }
        return ans;
    }
}
public class Pivotindexmediumproblem {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {9, 12, 5, 10, 14, 3, 10};
        int pivot = 10;
        int[] result = solution.pivotArray(nums, pivot);
        System.out.print("Pivoted array: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}