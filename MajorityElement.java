//Given elemnt that appears more than n/3 times.

import java.util.HashMap;

public class MajorityElement {
    public static void main(String args[]){
        int nums[]={1,3,2,5,1,3,1,5,1};
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(int i:map.keySet()){
            if(map.get(i)>n/3){
                System.out.println(i);
            }
        }
    }
}
