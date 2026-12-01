import java.util.HashSet;

public class RemoveDuplifrmSortArray {
    public static void main(String[] args) {
    int nums[]={0,1,1,1,2,2,3};
    HashSet<Integer> set=new HashSet<>();
    for(int i=0;i<nums.length;i++){
        set.add(nums[i]);
    }
    for(int i:set){
        System.out.print(i+" ");
    }
}
}
