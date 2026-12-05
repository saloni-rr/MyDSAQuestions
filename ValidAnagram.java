import java.util.HashMap;
import java.util.Scanner;
public class ValidAnagram {
    public static boolean checkAnagram(String s,String t){
    HashMap<Character,Integer> map=new HashMap<>();
    for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
        map.put(ch,map.getOrDefault(ch,0)+1);
    }
    
    for(int i=0;i<t.length();i++){
        char ch=t.charAt(i);
        if(map.get(ch)!=null){
            map.put(ch,map.get(ch)-1);
        }else{
           return false;
        }
    }
    return map.isEmpty();
    }

    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter String s:");
    String s=sc.nextLine();
    System.out.println("Enter String t:");
    String t=sc.nextLine();

    System.out.print(checkAnagram(s,t));
    }
}
