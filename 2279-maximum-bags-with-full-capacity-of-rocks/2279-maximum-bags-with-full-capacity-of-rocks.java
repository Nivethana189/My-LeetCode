import java.util.Arrays;

class Solution {
    public int maximumBags(int[] capacity, int[] rocks, int additionalRocks) {
        int n = capacity.length;
        int[] needed = new int[n];
        
        // Calculate remaining rocks needed for each bag
        for (int i = 0; i < n; i++) {
            needed[i] = capacity[i] - rocks[i];
        }
        
        // Sort ascending to fill the easiest bags first
        Arrays.sort(needed);
        
        int fullBags = 0;
        for (int i = 0; i < n; i++) {
            if (additionalRocks >= needed[i]) {
                additionalRocks -= needed[i];
                fullBags++;
            } else {
                break;
            }
        }
        return fullBags;
    }
}
