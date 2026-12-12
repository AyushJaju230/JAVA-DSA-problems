
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int n = candies.length;
        int maxcandies = candies[0];
        for(int i = 0; i<n; i++){
            if(candies[i] > maxcandies){
                maxcandies = candies[i];
            }
        }
        List<Boolean> ans = new ArrayList<>();
        for(int i = 0; i<n; i++){
            if(candies[i] + extraCandies >= maxcandies){
                ans.add(true);
            }
            else{
                 ans.add(false);
            }
        } 
        return ans;
    }
}
public class kidsWithCandies {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] candies = {2, 3, 5, 1, 3};
        int extraCandies = 3;
        List<Boolean> result = solution.kidsWithCandies(candies, extraCandies);
        System.out.println(result);
    }
}
