class Solution {
    public int flipLights(int n, int presses) {
         HashSet<String> set = new HashSet<>();

        // Only first 6 bulbs are needed
        n = Math.min(n, 6);

        // Try all 16 possible button combinations
        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            // Check whether exactly 'presses' is possible
            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            StringBuilder sb = new StringBuilder();

            // Initially all bulbs are ON
            for (int i = 1; i <= n; i++) {

                boolean on = true;

                // Button 1: Flip all bulbs
                if ((mask & 1) != 0) {
                    on = !on;
                }

                // Button 2: Flip even bulbs
                if ((mask & 2) != 0 && i % 2 == 0) {
                    on = !on;
                }

                // Button 3: Flip odd bulbs
                if ((mask & 4) != 0 && i % 2 == 1) {
                    on = !on;
                }

                // Button 4: Flip bulbs at positions 1, 4, 7, ...
                if ((mask & 8) != 0 && i % 3 == 1) {
                    on = !on;
                }

                sb.append(on ? '1' : '0');
            }

            // Store unique configurations
            set.add(sb.toString());
        }

        return set.size();
    }
}