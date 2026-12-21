package leetcode;

import java.util.Arrays;

/**
 * 3545. 不同字符数量最多为 K 时的最少删除数
 */
public class Solution3545 {
    public int minDeletion(String s, int k) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            cnt[c - 'a']++;
        }
        Arrays.sort(cnt);
        int sum = 0;
        for (int i = 0; i < 26 - k; i++) {
            sum += cnt[i];
        }
        return sum;
    }
}
