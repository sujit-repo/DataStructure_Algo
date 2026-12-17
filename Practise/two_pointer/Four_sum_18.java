import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Four_sum_18 {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        int n=nums.length;
        for(int i=0;i<n-3;i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            for(int j=i+1;j<n-2;j++){
                if(j>i+1 && nums[j]==nums[j-1]) continue;
                int k=j+1;
                int l=n-1;
                while(k<l){
                    long sum=(long)nums[i]+nums[j]+nums[k]+nums[l];
                    if(sum==target){
                        List<Integer> temp = new ArrayList<>();
                        temp.add(nums[i]);
                        temp.add(nums[j]);
                        temp.add(nums[k]);
                        temp.add(nums[l]);
                        ans.add(temp);
                        while(k<l && nums[k+1]==nums[k]) k++;
                        while(k<l && nums[l-1]==nums[l]) l--;
                        k++;
                        l--;
                    } else if(sum>target){
                        l--;
                    } else {
                        k++;
                    }
                }
            }
        }
        return ans;
    }
}
