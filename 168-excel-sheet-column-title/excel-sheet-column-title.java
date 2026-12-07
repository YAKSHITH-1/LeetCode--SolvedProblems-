
class Solution {
    public String convertToTitle(int columnNumber) {
        char[] result = new char[10];
        int index = result.length - 1;

        while (columnNumber > 0) {
            columnNumber--;

            result[index--] = (char) ('A' + columnNumber % 26);

            columnNumber /= 26;
        }

        return new String(result, index + 1, result.length - index - 1);
    }
}
