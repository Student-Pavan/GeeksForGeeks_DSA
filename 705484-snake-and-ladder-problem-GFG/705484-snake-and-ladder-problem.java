class Solution {
    public int minThrows(int n, int[] lad, int[] sn) {

        int total = n * n;

        int[] jump = new int[total + 1];

        // Ladders
        for (int i = 0; i < lad.length; i += 2) {
            jump[lad[i]] = lad[i + 1];
        }

        // Snakes
        for (int i = 0; i < sn.length; i += 2) {
            jump[sn[i]] = sn[i + 1];
        }

        Queue<Integer> q = new LinkedList<>();

        boolean[] vis = new boolean[total + 1];

        int moves = 0;

        q.offer(1);
        vis[1] = true;

        while (!q.isEmpty()) {

            int size = q.size();

            while(size-- > 0) {

                int curr = q.poll();

                for (int dice = 1; dice <= 6; dice++) {

                    int next = curr + dice;

                    if (next > total) {
                        continue;
                    }

              
                    if (jump[next] != 0) {
                        next = jump[next];
                    }

               
                    if (next == total) {
                        return moves + 1;
                    }

                    if (!vis[next]) {
                        vis[next] = true;
                        q.offer(next);
                    }
                }
            }

            moves++;
        }

        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna