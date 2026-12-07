public class Remove_Duplicates_From_Sorted_Array_26 {
    public int removeDuplicates(int[] nums) {
        int l=0;
        int r=l;
        while(r<nums.length){
            if(nums[l]==nums[r]){
                r++;
            } else{
                l++;
                nums[l]=nums[r];
                l++;
            }
        }
        return l+1;    
    }
}
