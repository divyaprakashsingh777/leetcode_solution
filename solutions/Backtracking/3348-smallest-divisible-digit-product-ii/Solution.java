import java.util.*;

class Solution {

    private static final Map<Integer, Map<Integer, Integer>> FACTORS = new HashMap<>();

    static {
        FACTORS.put(0, Map.of());
        FACTORS.put(1, Map.of());
        FACTORS.put(2, Map.of(2, 1));
        FACTORS.put(3, Map.of(3, 1));
        FACTORS.put(4, Map.of(2, 2));
        FACTORS.put(5, Map.of(5, 1));
        FACTORS.put(6, Map.of(2, 1, 3, 1));
        FACTORS.put(7, Map.of(7, 1));
        FACTORS.put(8, Map.of(2, 3));
        FACTORS.put(9, Map.of(3, 2));
    }

    public String smallestNumber(String num, long t) {
        Pair primeInfo = getPrimeCount(t);
        if (!primeInfo.ok) return "-1";

        Map<Integer, Integer> need = primeInfo.count;

        Map<Integer, Integer> factorCnt = getFactorCount(need);
        if (sumValues(factorCnt) > num.length())
            return construct(factorCnt);

        Map<Integer, Integer> prefix = getPrimeCount(num);

        int firstZero = num.indexOf('0');
        if (firstZero == -1) {
            firstZero = num.length();
            if (isSubset(need, prefix))
                return num;
        }

        for (int i = num.length() - 1; i >= 0; --i) {
            int d = num.charAt(i) - '0';
            prefix = subtract(prefix, FACTORS.get(d));

            int remain = num.length() - 1 - i;

            if (i > firstZero) continue;

            for (int nd = d + 1; nd <= 9; nd++) {
                Map<Integer, Integer> req =
                        getFactorCount(subtract(subtract(need, prefix), FACTORS.get(nd)));

                if (sumValues(req) <= remain) {
                    int ones = remain - sumValues(req);
                    return num.substring(0, i)
                            + nd
                            + "1".repeat(ones)
                            + construct(req);
                }
            }
        }

        factorCnt = getFactorCount(need);
        return "1".repeat(num.length() + 1 - sumValues(factorCnt))
                + construct(factorCnt);
    }

    static class Pair {
        Map<Integer, Integer> count;
        boolean ok;

        Pair(Map<Integer, Integer> c, boolean o) {
            count = c;
            ok = o;
        }
    }

    private Pair getPrimeCount(long t) {
        Map<Integer, Integer> cnt = new HashMap<>();
        cnt.put(2, 0);
        cnt.put(3, 0);
        cnt.put(5, 0);
        cnt.put(7, 0);

        int[] primes = {2, 3, 5, 7};

        for (int p : primes) {
            while (t % p == 0) {
                t /= p;
                cnt.put(p, cnt.get(p) + 1);
            }
        }

        return new Pair(cnt, t == 1);
    }

    private Map<Integer, Integer> getPrimeCount(String num) {
        Map<Integer, Integer> cnt = new HashMap<>();
        cnt.put(2, 0);
        cnt.put(3, 0);
        cnt.put(5, 0);
        cnt.put(7, 0);

        for (char c : num.toCharArray()) {
            for (Map.Entry<Integer, Integer> e : FACTORS.get(c - '0').entrySet()) {
                cnt.put(e.getKey(), cnt.get(e.getKey()) + e.getValue());
            }
        }

        return cnt;
    }

    private Map<Integer, Integer> getFactorCount(Map<Integer, Integer> cnt) {
        int c8 = cnt.get(2) / 3;
        int rem2 = cnt.get(2) % 3;

        int c9 = cnt.get(3) / 2;
        int c3 = cnt.get(3) % 2;

        int c4 = rem2 / 2;
        int c2 = rem2 % 2;

        int c6 = 0;

        if (c2 == 1 && c3 == 1) {
            c2 = 0;
            c3 = 0;
            c6 = 1;
        }

        if (c3 == 1 && c4 == 1) {
            c2 = 1;
            c6 = 1;
            c3 = 0;
            c4 = 0;
        }

        Map<Integer, Integer> res = new HashMap<>();
        res.put(2, c2);
        res.put(3, c3);
        res.put(4, c4);
        res.put(5, cnt.get(5));
        res.put(6, c6);
        res.put(7, cnt.get(7));
        res.put(8, c8);
        res.put(9, c9);

        return res;
    }

    private String construct(Map<Integer, Integer> f) {
        StringBuilder sb = new StringBuilder();
        for (int d = 2; d <= 9; d++) {
            for (int i = 0; i < f.get(d); i++)
                sb.append(d);
        }
        return sb.toString();
    }

    private boolean isSubset(Map<Integer, Integer> a, Map<Integer, Integer> b) {
        for (int k : a.keySet()) {
            if (b.get(k) < a.get(k))
                return false;
        }
        return true;
    }

    private Map<Integer, Integer> subtract(Map<Integer, Integer> a,
                                           Map<Integer, Integer> b) {
        Map<Integer, Integer> res = new HashMap<>(a);
        for (Map.Entry<Integer, Integer> e : b.entrySet()) {
            int k = e.getKey();
            res.put(k, Math.max(0, res.get(k) - e.getValue()));
        }
        return res;
    }

    private int sumValues(Map<Integer, Integer> map) {
        int ans = 0;
        for (int v : map.values())
            ans += v;
        return ans;
    }
}