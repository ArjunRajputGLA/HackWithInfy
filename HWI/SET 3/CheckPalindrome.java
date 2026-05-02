public class CheckPalindrome {
    public static void main(String args[]){
        String str = "saippuakivikauppias";
        StringBuilder rev = new StringBuilder(str);
        rev.reverse();
        System.out.println(str.equals(rev.toString()));
    }
} 