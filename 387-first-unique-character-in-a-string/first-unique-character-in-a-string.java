import java.util.*;
class Solution {
    public int firstUniqChar(String s) {
        int freq[] = new int[26];
    
        LinkedHashMap<Character,Integer> map = new LinkedHashMap<>();
char ch = 0;
        for(int i = 0;i<s.length();i++) {
            ch = s.charAt(i);
            map.put(ch ,map.getOrDefault(ch,0) + 1);

    }
    ch = 0;
    for(Map.Entry<Character,Integer> entry : map.entrySet()) {
        if(entry.getValue() == 1) {
            ch = entry.getKey();
            break;
        }
    }
    if(ch == 0) {
        return -1;
    }
    for(int i = 0;i<s.length();i++) {
        if(ch == s.charAt(i)) {
            return i;
        }
    }
    return -1;


}
}