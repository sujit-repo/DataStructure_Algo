public class Valid_Palindrome_125 {
    public boolean isPalindrome(String s) {
         s=s.trim(); //Removes all whitespaces
         int n=s.length();

         if(n==0) return true;
         if(n==1){
            return Character.isLetterOrDigit(s.charAt(0))?true:false;
         }
         int left=0;
         int right=n-1;
         while(left<right){
            char x=s.charAt(left);
            char y=s.charAt(right);
            if(!Character.isLetterOrDigit(x)){
                left++;continue;
            }
            if(!Character.isLetterOrDigit(y)){
                right--;continue;
            }
            if(Character.toLowerCase(x)!=Character.toLowerCase(y))
                return false;
            left++;right--;
         }
         return true;
    }

    public static void main(String[] args) {
        Valid_Palindrome_125 obj =new Valid_Palindrome_125();
        System.out.println(obj.isPalindrome("A man, a plan, a canal: Panama"));
    }
}
