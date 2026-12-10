
class Solution {
    public boolean validPalindrome(String s) {
        int left = 0, right = s.length() - 1, c = 0;

        while (left < right) {
            if (s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
            }
            else if (c == 0) {
                c++;

                if (isPalindrome(s, left + 1, right)) {
                    left++;
                }
                else if (isPalindrome(s, left, right - 1)) {
                    right--;
                }
                else {
                    return false;
                }
            }
            else {
                return false;
            }
        }

        return true;
    }

    public boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right))
                return false;

            left++;
            right--;
        }
        return true;
    }
}
