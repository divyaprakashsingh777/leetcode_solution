class Solution {
    public int maxProduct(int n) {
        int first = 0;
        int secound = 0;
        while ( n>0) {
            int digit = n%10;// last digit nikal kr check kr rhe h
            if(digit >= first) {
                secound = first;
                first = digit;

            } else if(digit > secound) {
                secound = digit;
            }
            n /= 10; // remove the last digit
        }
        return first * secound;
    }
}