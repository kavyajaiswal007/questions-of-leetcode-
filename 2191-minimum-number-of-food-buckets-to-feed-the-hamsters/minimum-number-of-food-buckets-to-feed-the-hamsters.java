class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // 1. Already fed by a bucket on the left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                
                // 2. Greedily place a bucket on the right if possible
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                } 
                // 3. Otherwise, place a bucket on the left
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    buckets++;
                } 
                // 4. Trapped with no adjacent empty spots
                else {
                    return -1;
                }
            }
        }
        
        return buckets;
    }
}
