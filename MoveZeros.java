public class MoveZeros {
    public static void main(String args[]){
    int nums[] = {0,1,0,3,12};
    int idx=0;
    for(int i=0;i<nums.length;i++){
        if(nums[i]!=0){
            int t=nums[idx];
           nums[idx]=nums[i];
           nums[i]=t;
           idx++;
        }
    }
    for(int i=0;i<nums.length;i++){
        System.out.print(nums[i]+" ");
    }
    }
}
