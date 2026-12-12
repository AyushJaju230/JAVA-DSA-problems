class Solution {
    public int numberOfEmployeesWhoMetTarget(int[] hours, int target) {
        int n = hours.length;
        int count = 0;
        for(int i = 0; i<n; i++){
            if(hours[i] >= target){
                count++;
            }
        }
        return count;
    }
}
public class numberOfEmployeesWhoMetTarget {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] hours = {5, 8, 6, 10, 7};
        int target = 7;
        int result = solution.numberOfEmployeesWhoMetTarget(hours, target);
        System.out.println("Number of employees who met the target: " + result);
    }
}