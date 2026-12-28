class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        int active = 0;
        int added = 0;
        int i = 0;
        while (i < n) {
            active += diff[i];
            if (active > 0) {
                i++;
            } else {
                added++;
                for (int step = 1; step <= 2; step++) {
                    if (i + step < n) {
                        active += diff[i + step];
                    }
                }
                i += 3;
            }
        }
        return added;
    }
}