public class Remov_Duplicates_From_Array_II_80 {
    public int removeDuplicates(int[] nums) {
        int l=0;
        int r=0;
        int k=2;
        while(r<nums.length){
            if(l<k || nums[r]!=nums[l-k]){
                nums[l]=nums[r];
                l++;
            }
            r++;
        }   
        return l-1;
    }
}
