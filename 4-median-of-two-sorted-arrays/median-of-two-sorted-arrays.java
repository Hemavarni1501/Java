class Solution {
    public double findMedianSortedArrays(int[] A, int[] B) {
        // Always binary-search on the smaller array
        if (A.length > B.length) 
            return findMedianSortedArrays(B, A);

        int m = A.length, n = B.length;
        int left = 0, right = m;
        int totalLeft = (m + n + 1) / 2;

        while (left <= right) {
            int i = left + (right - left) / 2;  // cut in A
            int j = totalLeft - i;             // cut in B

            int Aleft  = (i == 0) ? Integer.MIN_VALUE : A[i - 1];
            int Aright = (i == m) ? Integer.MAX_VALUE : A[i];
            int Bleft  = (j == 0) ? Integer.MIN_VALUE : B[j - 1];
            int Bright = (j == n) ? Integer.MAX_VALUE : B[j];

            if (Aleft <= Bright && Bleft <= Aright) {
                // correct partition
                if ((m + n) % 2 == 1)
                    return Math.max(Aleft, Bleft);
                else
                    return (Math.max(Aleft, Bleft) + Math.min(Aright, Bright)) / 2.0;
            }
            else if (Aleft > Bright) {
                right = i - 1;
            } else {
                left = i + 1;
            }
        }

        return 0; // will never reach here
    }
}