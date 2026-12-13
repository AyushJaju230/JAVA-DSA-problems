class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int n = nums.length;
        int ans[] = new int[n];
       for(int i = 0; i<n; i++){
        int count = 0;
        for(int j = 0; j<n; j++){
            if(j == i){
                continue;
            }
            if(nums[j] < nums[i]){
                count++;
                ans[i] = count;
            }
        }
       }
       return ans;
    }
}
public class smallerNumbersThanCurrent {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {8, 1, 2, 2, 3};
        int[] result = solution.smallerNumbersThanCurrent(nums);
        System.out.print("Smaller numbers than current: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
