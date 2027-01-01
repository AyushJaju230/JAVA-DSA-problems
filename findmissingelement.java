import java.util.ArrayList;
import java.util.List;
class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int n = nums.length;
        int min = nums[0];
        int max = nums[0];
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i = 0; i<n; i++){
            if(min > nums[i]){
                min = nums[i];
            }
            if(max < nums[i]){
                max = nums[i];
            }
        }
               while(min <= max){
               boolean found = false;
               for(int j = 0; j < n; j++){
               if(min == nums[j]){
               found = true;
               break;
        }
        }
        if(!found){
        ans.add(min);
        }
           min++;
           }
            return ans;        
            }
    }
    public class findmissingelement {
        public static void main(String[] args) {
            Solution solution = new Solution();
            int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};
            List<Integer> missingElements = solution.findMissingElements(nums);
            System.out.println("The missing elements are: " + missingElements);
        }
    }