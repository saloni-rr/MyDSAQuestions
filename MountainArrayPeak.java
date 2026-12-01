public class MountainArrayPeak {
    public static void main(String args[]){
    int arr[] = {1, 3, 5, 7, 6, 5, 4, 2};
    int max=Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
      if(max<arr[i]){
        max=arr[i];
      }
     }
     System.out.println(max);
    }
}
