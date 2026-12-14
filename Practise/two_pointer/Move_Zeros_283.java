public class Move_Zeros_283 {
public void moveZeroes(int[] nums) {
        int l=0;
        int r=0;
        while(r<nums.length){
            if(nums[r]!=0){
                swap(nums,l,r);
                l++;
            }
            r++;
        }
    }

    private void swap(int[] nums, int l, int r){
        int temp=nums[l];
        nums[l]=nums[r];
        nums[r]=temp;
    }
}
