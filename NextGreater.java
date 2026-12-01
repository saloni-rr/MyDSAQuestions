import java.util.Stack;
public class NextGreater {
    public static void main(String[] args) {
    Stack<Integer> stack=new Stack<>();
    int arr[]={6,8,0,1,3};
     //[8,-1,1,3,-1]
    int nums[]=new int[arr.length];
    for(int i=arr.length-1;i>=0;i--){
        while(!stack.isEmpty() && arr[stack.peek()]<=arr[i]){
          stack.pop();
        }
        if(stack.isEmpty()){
           nums[i]=-1;
        }else{
            nums[i]=arr[stack.peek()];
        }
        stack.push(i);
    }
    for(int i=0;i<nums.length;i++){
        System.out.print(nums[i]+" ");
    }
}
}
