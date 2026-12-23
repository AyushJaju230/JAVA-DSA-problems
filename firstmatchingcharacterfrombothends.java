class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for(int i = 0; i<n; i++){
            if(s.charAt(i) == s.charAt(n-i-1)){
                return 1;
            }
        }
        return -1;
    }
}
public class firstmatchingcharacterfrombothends {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "abca";
        int result = solution.firstMatchingIndex(s);
        System.out.println("First matching character from both ends: " + result);
    }
}