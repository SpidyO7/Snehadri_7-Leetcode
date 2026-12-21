import java.util.*;

class Solution {
    Set<String> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        return solve(s1, s2, 0, 0, 0);
    }

    public boolean solve(String s1, String s2, int i, int j, int diff) {
        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        visited.add(key);

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < s1.length() && k < i + 3; k++) {
                if (!Character.isDigit(s1.charAt(k))) break;

                num = num * 10 + (s1.charAt(k) - '0');

                if (solve(s1, s2, k + 1, j, diff + num)) {
                    return true;
                }
            }
        }

        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < s2.length() && k < j + 3; k++) {
                if (!Character.isDigit(s2.charAt(k))) break;

                num = num * 10 + (s2.charAt(k) - '0');

                if (solve(s1, s2, i, k + 1, diff - num)) {
                    return true;
                }
            }
        }

        if (diff > 0 && j < s2.length() && Character.isLetter(s2.charAt(j))) {
            if (solve(s1, s2, i, j + 1, diff - 1)) {
                return true;
            }
        }

        if (diff < 0 && i < s1.length() && Character.isLetter(s1.charAt(i))) {
            if (solve(s1, s2, i + 1, j, diff + 1)) {
                return true;
            }
        }

        if (diff == 0 && i < s1.length() && j < s2.length()
                && s1.charAt(i) == s2.charAt(j)
                && Character.isLetter(s1.charAt(i))) {
            return solve(s1, s2, i + 1, j + 1, 0);
        }

        return false;
    }
}