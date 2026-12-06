public class Reverse_String_344 {

    public void reverseString(char[] s) {
        int n=s.length;
        int left=0;
        int right=n-1;

        while(left<right){
            char temp=s[left];
            s[left]=s[right];
            s[right]=temp;
            left++;
            right--;
        }
    }
}
