public class Valid_Palindrome_II_680 {
    public boolean validPalindrome(String s) {
        if(s.length()<=1) return true;
        return isPalindrome(s, 0, s.length()-1, 0,1); 
    }

    private boolean isPalindrome(String s, int l, int r, int count,int k){
        if(l>=r) return true; //Terminal condition
        if(s.charAt(l)!=s.charAt(r)){
            if(count<k){
                return isPalindrome(s, l+1, r, count+1,k) || isPalindrome(s, l,r-1, count+1,k);
            } else
                return false;
        } else {
            return isPalindrome(s, l+1, r-1, count,k); 
        }
    }
}
