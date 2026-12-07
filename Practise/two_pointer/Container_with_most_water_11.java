public class Container_with_most_water_11 {
     public int maxArea(int[] height) {
        int max=Integer.MIN_VALUE;
        int l=0;
        int r=height.length-1;
        while(r>=l){
            System.out.println("area="+Math.min(height[l], height[r])*(r-l));
            max=Math.max(max,Math.min(height[l], height[r])*(r-l));
            if(height[l]<height[r])l++;
            else r--;
        }
        return max;
    }
    public static void main(String[] args) {
        Container_with_most_water_11 obj = new Container_with_most_water_11();
        //obj.maxArea(new int[]{1,8,6,2,5,4,8,3,7});
        obj.maxArea(new int[]{8,7,2,1});
    }
}
