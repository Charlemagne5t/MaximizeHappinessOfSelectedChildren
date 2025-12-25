import java.util.Arrays;

class Solution {
    public long maximumHappinessSum(int[] happiness, int k) {
        long res = 0;
        Arrays.sort(happiness);
        int sub = 0;

        for (int i = happiness.length - 1; i >= happiness.length - k; i--) {
            if (sub >= happiness[i]) {
                break;
            }
            res += happiness[i] - sub;
            sub++;
        }

        return res;
    }
}