class Solution {
    public String reverseWords(String s) {
        StringBuilder ans = new StringBuilder();
        int i = s.length()-1;
        while(i >= 0){
            //jab tak i ek valid index hai and string pee word pee space hai 
            //tab tak uss space koo mai remove and ignore karte rahuga and i moves backward
            while(i >= 0 && s.charAt(i) == ' '){
                i--;
            }
            
            if(i < 0){//for an invalid case
                break;
            }
            //make a new variable j
            int j = i;
            //logic for agar j mera valid index hai (i.e contains any character) && 
            //string kee andar iss index pee character hai not an space in that case move j backward and jaise hii j space value pee aya ruk jao
            while(j >=0 && s.charAt(j) != ' '){
                j--;
            }
            //abb iss word koo apne answer mee append karna hai
            ans.append(s.substring(j+1 , i+1));
            //remove unnecessary space where j is standing and add a space in ans
            while(j >= 0 && s.charAt(j) == ' '){
                j--;
            }
            //agar j<0 hai iska matlab 1st element pee upar tha and 1st word no space needed
            //j > 0 iska matlab space needed
            if(j >= 0){
                ans.append(' ');
            }
            //place i at last index of the remaining string
            i = j;
        }
        return ans.toString();
    }
}
public class reversewordinastring {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "  hello world  ";
        String result = solution.reverseWords(s);
        System.out.println("Reversed words in string: '" + result + "'");
    }
}