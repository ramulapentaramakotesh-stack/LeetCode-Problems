import java.util.*;
class Solution {
    public char findTheDifference(String s, String t) {
        int freq1[] = new int[26];
        int freq2[] = new int[26];
        char ch = 0;
        Arrays.fill(freq1,0);
        
        Arrays.fill(freq2,0);
        for(int i=0;i<s.length();i++) {
            ch = s.charAt(i);
            freq1[ch-'a']++;
            ch = t.charAt(i);
            freq2[ch-'a']++;
        }
        ch = t.charAt(t.length()-1);
        freq2[ch -'a']++;

        for(int i = 0;i<26;i++) {
            if(freq1[i] != freq2[i]) {
                return (char)('a' + i);
            }
        }
        return 0;
        
    }
}