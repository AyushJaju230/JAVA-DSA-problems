import java.util.ArrayList;
import java.util.List;
class FindWordsContainCharacter {
    public static List<Integer> findWordsContaining(String[] words, char x) {
        int n = words.length;
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (words[i].indexOf(x) != -1) {
                ans.add(i);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        String[] words = {"abc", "bcd", "aaaa", "cbc"};
        char x = 'a';

        List<Integer> result = findWordsContaining(words, x);

        System.out.println(result);
    }
}
