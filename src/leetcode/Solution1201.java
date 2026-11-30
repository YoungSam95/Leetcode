package leetcode;

/**
 * 1201. 丑数 III
 */
public class Solution1201 {
    public int nthUglyNumber(int n, int a, int b, int c) {
        // 预处理四个最小公倍数，使得每次计算 f(x) 只需要 O(1) 时间
        long lab = lcm(a, b);
        long lac = lcm(a, c);
        long lbc = lcm(b, c);
        long labc = lcm(lab, c);

        // 二分最小的满足 f(x) >= n 的 x，即为第 n 个丑数
        long lo = 1, hi = 2000000000L;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (countUgly(mid, a, b, c, lab, lac, lbc, labc) >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return (int) lo;
    }

    // 容斥原理：计算 [1, x] 中丑数的个数
    private long countUgly(long x, long a, long b, long c, long lab, long lac, long lbc, long labc) {
        return x / a + x / b + x / c - x / lab - x / lac - x / lbc + x / labc;
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
}
