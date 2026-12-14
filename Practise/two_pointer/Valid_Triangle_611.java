import java.util.Arrays;

public class Valid_Triangle_611 {
    public int triangleNumber(int[] nums) {
        Arrays.sort(nums);
        int k=nums.length-1;
        int count=0;
        while(k>=2){
            int l=0;
            int r=k-1;
            while(l<r){
                int sum=nums[l]+nums[r];
                if(sum>nums[k]) {
                    count+=r-l;
                    r--;    
                } else{
                    l++;
                }
            }
            k--;
        }
        return count;
    }
}
