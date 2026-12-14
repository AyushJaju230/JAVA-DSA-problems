class Solution {
    public int countNegatives(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int count = 0;
        for(int row = 0; row<n; row++){
            for(int col = 0; col < m; col++){
                if(grid[row][col] < 0){
                    count++;
                }
            }
        }
         return count;
}
}
public class countnegativenumberinasortedArray {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[][] grid = {{4, 3, 2, -1}, {3, 2, 1, -1}, {1, 1, -1, -2}, {-1, -1, -2, -3}};
        int result = solution.countNegatives(grid);
        System.out.println("Count of negative numbers in the sorted array: " + result);
    }
}