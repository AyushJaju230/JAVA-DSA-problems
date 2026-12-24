class Solution {
    public String removeOccurrences(String s, String part) {
        //by brute force approach 
        //1.)we can search part in s 
        //2.)remove part in s 
        //run till 2 steps upto like when no part can contain the s
        while(s.contains(part)){
            //search part inside an s
            int index = s.indexOf(part);
            //remove that part from s one by one then after that combine the left and right substring from an beelonging (i.e. cut part)
            s = s.substring(0 , index) + s. substring(index + part.length());
            //s.substring(0 , index)  --> for left part
            //s. substring(index + part.length() --> for right part
        }
        return s;
    }
}
public class RemoveAllOccurrenceInAString {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "daabcbaabcbc";
        String part = "abc";
        String result = solution.removeOccurrences(s, part);
        System.out.println("Result after removing occurrences: " + result);
    }
}