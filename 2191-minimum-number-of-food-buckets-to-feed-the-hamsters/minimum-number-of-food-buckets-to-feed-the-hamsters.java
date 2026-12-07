class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // Already fed by a bucket placed at i - 1
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                // Greedily place a bucket to the right if empty so it can also feed i + 2
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                }
                // Otherwise place a bucket to the left if empty
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    buckets++;
                }
                // No valid empty spot adjacent to this hamster
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}