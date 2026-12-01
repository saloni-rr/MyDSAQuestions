public class TrappingRainWater{
    public static int trappedWater(int heights[]){
    int leftMax[]=new int[heights.length];
    leftMax[0]=heights[0];
    for(int i=1;i<heights.length;i++){
        leftMax[i]=Math.max(leftMax[i-1],heights[i]);
    }
    int rightMax[]=new int[heights.length];
    rightMax[heights.length-1]=heights[heights.length-1];
    for(int i=heights.length-2;i>=0;i--){
        rightMax[i]=Math.max(rightMax[i+1],heights[i]);
    }
    int trapped=0;
    for(int i=0;i<heights.length;i++){
        int min=Math.min(leftMax[i],rightMax[i]);
        trapped+=min-heights[i];
    }
    return trapped;
    }
    public static void main(String args[]){
    int heights[]={4,2,0,6,3,2,5};
    System.out.println(trappedWater(heights));
    }
}