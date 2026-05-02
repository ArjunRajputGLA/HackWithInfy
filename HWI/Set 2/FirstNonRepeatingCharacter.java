public class FirstNonRepeatingCharacter {
    public static void main(String args[]){
        String str = "leetcode";
        int[] freq = new int[26];
        boolean found = false;
        for(char ch: str.toCharArray()){
            freq[ch - 'a']++;
        }
        for(int i = 0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(freq[ch - 'a'] == 1){
                System.out.println(i);
                found = true;
                break;
            }
        }
        if(!found) System.out.println(-1);
    }
} 