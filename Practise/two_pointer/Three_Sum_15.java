import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Three_Sum_15 {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();    
        int n=nums.length;
        for(int k=0;k<n-2;k++){
            if(k>0 && nums[k]==nums[k-1]){
                continue;
            }
            int i=k+1;
            int j=n-1;
            while(i<j){ 
                int sum=nums[k]+nums[i]+nums[j];
                if(sum==0){
                    List<Integer> temp=new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[k]);
                    ans.add(temp);
                    while(i<j && nums[i]==nums[i+1])i++;
                    while(i<j && nums[j]==nums[j-1])j--;
                    i++;
                    j--;
                } else if(sum<0){
                    i++;
                } else {
                    j--;
                }
            }
        }
        return ans;
    }
}
