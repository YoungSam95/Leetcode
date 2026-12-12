package leetcode;

/**
 * 1844. 将所有数字用字符替换
 */
public class Solution1844 {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        for (int i = 1; i < arr.length; i += 2) {
            arr[i] = (char)(arr[i-1] + (arr[i] - '0'));
        }
        return new String(arr);
    }
}
