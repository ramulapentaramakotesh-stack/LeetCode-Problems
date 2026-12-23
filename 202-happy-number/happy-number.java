class Solution {
    public int digitSum(int n) {
        int sum = 0;
        int digit = 0;
        while(n>0) {
        digit = n%10;
        sum += (digit*digit);
        n = n/10;
        }
        return sum;
   }

    public boolean isHappy(int n) {
        HashSet<Integer> set = new HashSet<>();
        int sum = 0;
        while(true) {
            sum = digitSum(n);
            if(sum == 1) {
                return true;
            } else {
                if(set.contains(sum)) {
                    return false;
                } else {
                    n = sum;
                    set.add(sum);
                }

            }
        }

    }
}