public class ValidPalindrome {
    public static boolean checkPalindrome(String s){
    String str=s.toLowerCase();
    StringBuilder myString=new StringBuilder("");
    for(int i=0;i<str.length();i++){
        if(Character.isLetterOrDigit(str.charAt(i))){
            myString.append(str.charAt(i));
        }
    }
    String original=myString.toString();
    String reversed=myString.reverse().toString();
    return original.equals(reversed);
    }
    public static void main(String args[]){
    String s = "A man, a plan, a canal: Panama";
    System.out.print(checkPalindrome(s));
    }

}
