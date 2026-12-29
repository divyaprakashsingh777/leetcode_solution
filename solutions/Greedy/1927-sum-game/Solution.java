class Solution {
    public boolean sumGame(String num) {
        int n = num.length();

        int diff = 0;
        int qLeft = 0;
        int qRight = 0;

        // First half
        for (int i = 0; i < n / 2; i++) {
            if (num.charAt(i) == '?') {
                qLeft++;
            } else {
                diff += num.charAt(i) - '0';
            }
        }

        // Second half
        for (int i = n / 2; i < n; i++) {
            if (num.charAt(i) == '?') {
                qRight++;
            } else {
                diff -= num.charAt(i) - '0';
            }
        }

        // Unequal number of ? on both sides
        if (qLeft != qRight) {
            int difference = Math.abs(qLeft - qRight);

            if (difference % 2 == 1) {
                return true;
            }

            diff += (qLeft - qRight) / 2 * 9;
        }

        return diff != 0;
    }
}