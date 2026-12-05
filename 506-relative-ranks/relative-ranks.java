
import java.util.*;

class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;

        int[] sorted = score.clone();
        Arrays.sort(sorted);

        Map<Integer, Integer> rank = new HashMap<>();

        for (int i = 0; i < n; i++) {
            rank.put(sorted[i], n - i);
        }

        String[] answer = new String[n];

        for (int i = 0; i < n; i++) {
            int r = rank.get(score[i]);

            if (r == 1) {
                answer[i] = "Gold Medal";
            } 
            else if (r == 2) {
                answer[i] = "Silver Medal";
            } 
            else if (r == 3) {
                answer[i] = "Bronze Medal";
            } 
            else {
                answer[i] = String.valueOf(r);
            }
        }

        return answer;
    }
}
