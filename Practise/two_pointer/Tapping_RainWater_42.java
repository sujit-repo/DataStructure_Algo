public class Tapping_RainWater_42 {
    public int trap(int[] height) {
        int n=height.length;
        if(n<=2) return 0;
        int[] leftMax=new int[n];
        int[] rightMax=new int [n];

        //Calculate the left max
        for(int i=0;i<n;i++){
            if(i==0) {
                leftMax[i]=height[i];
            } else {
                leftMax[i]=Math.max(leftMax[i-1], height[i]);
            }
        }

        //calculate the right max
        for(int i=n-1;i>=0;i--){
            if(i==n-1){
                rightMax[i]=height[i];
            } else {
                rightMax[i]=Math.max(rightMax[i+1], height[i]);
            }
        }

        //Compare leftMax and rightMax and store the min value & calculate sum
         int sum=0;
        for(int i=0;i<n;i++){
            leftMax[i]=Math.min(leftMax[i], rightMax[i]);
            sum+=leftMax[i]-height[i];
        }
        return sum;
    }
}
