package leetcode;

/**
 * 3884. 双端字符匹配
 */
public class Solution3884 {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i <= n / 2; i++) {
            if (s.charAt(i) == s.charAt(n - 1 - i)) {
                return i;
            }
        }
        return -1;
    }
}
