class Solution {
    public String reversePrefix(String s, int k) {
        int i = 0;
        int j = k-1;
        char[] arr = s.toCharArray();
        while(i<=j){
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        return new String(arr);
    }
}
public class Reversestringprefix {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "abcdefd";
        int k = 4;
        String result = solution.reversePrefix(s, k);
        System.out.println("Reversed prefix of the string: " + result);
    }
}