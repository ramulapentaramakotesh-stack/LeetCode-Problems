class Solution {
    public String reverseVowels(String s) {
        LinkedHashSet<Character> set = new LinkedHashSet<>();
        set.add('a');
        set.add('e');
        set.add('i');
        set.add('o');
        set.add('u');

        set.add('A');
        set.add('E');
        set.add('I');
        set.add('O');
        set.add('U');
        
        int index[] = new int[s.length()];
        int key = 0;
        for(int i = 0;i<s.length();i++) {
            if(set.contains(s.charAt(i))) {
                index[key++] = i;

            }

        }
        int left = 0;
        int right = key-1;
        char temp = 0;
        char res[] = s.toCharArray();
        while(left<right) {
            temp = res[index[left]];
            res[index[left]] = res[index[right]];
            res[index[right]] = temp;
            right--;
            left++;
        }
        return new String(res);
        
    }
}