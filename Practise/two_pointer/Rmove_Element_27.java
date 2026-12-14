public class Rmove_Element_27 {
    public int removeElement(int[] nums, int val) {
        int l=0;
        int r=0;
        while(r<nums.length){
            if(nums[r]!=val){
                swap(nums,l,r);
                l++;
            }
            r++;
        }
        return l;
    }

    private void swap(int[] nums, int l, int r){
        int temp=nums[l];
        nums[l]=nums[r];
        nums[r]=temp;
    }
}
