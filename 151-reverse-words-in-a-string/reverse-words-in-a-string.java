
class Solution {
    public String reverseWords(String s) {

        String result = "";
        int i = s.length() - 1;

        while (i >= 0) {

            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }

            if (i < 0) {
                break;
            }
            int end = i;

            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }

            int start = i + 1;

            if (result.length() > 0) {
                result += " ";
            }
            for (int j = start; j <= end; j++) {
                result += s.charAt(j);
            }
        }

        return result;
    }
}
