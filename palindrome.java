public class palindrome {
    public boolean isPalindrome(int x) {
        if(x < 0){
            return false;
        }
        int original = x;
        int reversenum = 0;
        while(x > 0){
            int digit = x % 10;
            reversenum = reversenum * 10 + digit;
            x = x / 10;
        }
        if(original == reversenum){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        palindrome solution = new palindrome();
        int x = 121;
        boolean result = solution.isPalindrome(x);
        System.out.println("Is " + x + " a palindrome? " + result);
    }
}
