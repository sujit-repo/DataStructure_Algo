import java.util.Arrays;

public class Three_Sum_Closest_16 {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int closest=Integer.MAX_VALUE;
        int n=nums.length;
        for(int i=0;i<n-2;i++){
            int l=i+1;
            int r=n-1;
            while(l<r){
                int sum=nums[i]+nums[l]+nums[r];
                if(sum-target==0)
                    return sum;
                if(Math.abs(sum-target)<Math.abs(closest-target))
                    closest=sum;
                if(sum>target)
                    r--;
                else
                    l++;
            }
        }
        return closest;
    }

}
