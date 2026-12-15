
import java.util.*;

class Solution {
    public List<String> letterCombinations(String digits) {

        List<String> result = new ArrayList<>();

        if (digits.isEmpty()) {
            return result;
        }

        String[] map = {
            "", "", "abc", "def",
            "ghi", "jkl", "mno",
            "pqrs", "tuv", "wxyz"
        };

        result.add("");

        for (char digit : digits.toCharArray()) {

            String letters = map[digit - '0'];
            List<String> temp = new ArrayList<>();

            for (String combination : result) {

                for (char letter : letters.toCharArray()) {
                    temp.add(combination + letter);
                }
            }

            result = temp;
        }

        return result;
    }
}
