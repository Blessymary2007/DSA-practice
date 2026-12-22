
class Solution {
    public int minDeletion(String s, int k) {
        int[] arr = new int[26];
        int distinct = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (arr[idx] == 0) {
                distinct++;
            }
            arr[idx]++;
        }

        if (distinct <= k) {
            return 0;
        }

        Arrays.sort(arr);

        int deletions = 0;
        int toRemove = distinct - k;

        for (int i = 0; i < 26 && toRemove > 0; i++) {
            if (arr[i] > 0) {
                deletions += arr[i];
                toRemove--;
            }
        }

        return deletions;
    }
}