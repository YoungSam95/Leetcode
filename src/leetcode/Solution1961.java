package leetcode;

/**
 * 1961. 检查字符串是否为数组前缀
 */
public class Solution1961 {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();
        for (String word : words) {
            for (char ch : word.toCharArray()) {
                if (i < n && ch == s.charAt(i)) {
                    ++i;
                } else {
                    // s 提前遍历完成或当前字符不匹配
                    return false;
                }
            }
            if (i == n) {
                // 此时满足前缀定义
                return true;
            }
        }
        // 遍历完成 words 时 s 仍未遍历完成
        return false;
    }
}
