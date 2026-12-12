class Solution {
    public int minMoves(int[] nums) {
        int n = nums.length;
        int moves = 0;
        int max = nums[0];
        for(int i = 0; i<n; i++){
            if(nums[i] > max){
                max = nums[i];
            }
        }
        for(int i = 0; i<n; i++){
            moves = moves + (max-nums[i]);
        }
        return moves;
    }
}
public class minimummovestoequalarray {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 2, 3};
        int result = solution.minMoves(nums);
        System.out.println("Minimum moves to equal array: " + result);
    }
}