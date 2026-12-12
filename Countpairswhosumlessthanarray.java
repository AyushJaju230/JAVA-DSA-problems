import java.util.List;
class Solution {
    public int countPairs(List<Integer> nums, int target) {
        int n = nums.size();
        int count = 0;
        for(int i = 0; i<n; i++){
            for(int j = i+1; j<n; j++){
                if(nums.get(i) + nums.get(j) < target){
                    count++;
                }
            }
        }
        return count;
        }
    }
    public class Countpairswhosumlessthanarray {
        public static void main(String[] args) {
            Solution solution = new Solution();
            List<Integer> nums = List.of(1, 2, 3, 4, 5);
            int target = 7;
            int result = solution.countPairs(nums, target);
            System.out.println("Count of pairs whose sum is less than " + target + ": " + result);
        }
    }
