class Solution {
    public String reversePrefix(String word, char ch) {
        int i = 0;
        int j = word.indexOf(ch);
        char[] arr = word.toCharArray();
        while(i<=j){
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        if(j == -1){
            return word;
        }
        return new String(arr);
    }
}
public class Reverseprefixofword {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String word = "abcdefd";
        char ch = 'd';
        String result = solution.reversePrefix(word, ch);
        System.out.println("Reversed prefix of the word: " + result);
    }
}