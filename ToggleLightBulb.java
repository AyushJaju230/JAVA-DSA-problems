import java.util.ArrayList;
import java.util.List;
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        int count[] = new int[101];
        List<Integer> ans = new ArrayList<>();
            for(int i = 0; i<n; i++){
            int bulb = bulbs.get(i);
            count[bulb]++;
        }
        for(int i = 1; i<=100; i++){
            if(count[i] % 2 != 0){
                ans.add(i);
            }
        }
        return ans;
    }
    }
    public class ToggleLightBulb {
        public static void main(String[] args) {
            Solution solution = new Solution();
            List<Integer> bulbs = new ArrayList<>();
            bulbs.add(1);
            bulbs.add(2);
            bulbs.add(3);
            bulbs.add(2);
            bulbs.add(1);
            List<Integer> result = solution.toggleLightBulbs(bulbs);
            System.out.println("Bulbs that remain on: " + result);
        }
    }
