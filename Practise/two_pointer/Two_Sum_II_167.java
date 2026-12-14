public class Two_Sum_II_167 {
    public int[] twoSum(int[] numbers, int target) {
        int l=0;
        int r=numbers.length-1;
        while(l<r){
            int sum=numbers[l]+numbers[r];
            if(sum==target)
                return new int[]{l,r};
            else if(sum>target)
                r--;
            else
                l++;
        }
        return new int[2];
    }
}
