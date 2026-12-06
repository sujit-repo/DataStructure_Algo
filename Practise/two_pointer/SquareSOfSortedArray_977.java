public class SquareSOfSortedArray_977 {
    public int[] sortedSquares(int[] nums) {
        int[] ans = new int[nums.length];
        int index=nums.length-1;
        int l=0;
        int r=nums.length-1;
        while(r>=l){
            int leftSquare=nums[l]*nums[l];
            int rightSquare=nums[r]*nums[r];
            if(leftSquare>rightSquare){
                ans[index]=leftSquare;
                l++;
            } else{
                ans[index]=rightSquare;
                r--;
            }
            index--;
        }
        return ans;
    }
}
