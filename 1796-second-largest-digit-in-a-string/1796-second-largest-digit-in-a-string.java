import java.util.*;

class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                set.add(ch - '0');
            }
        }

        int max = -1;
        int second = -1;

        for (int num : set) {
            if (num > max) {
                second = max;
                max = num;
            }
            else if (num > second) {
                second = num;
            }
        }

        return second;
    }
}