
class Solution {

    int[] parent;

    // Find the representative of a group
    public int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    public boolean[] friendRequests(
        int n,
        int[][] restrictions,
        int[][] requests
    ) {

        parent = new int[n];

        // Initially, everyone belongs to their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        // Process each friend request
        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            // Already in the same group
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean canMerge = true;

            // Check every restriction
            for (int[] restriction : restrictions) {

                int x = restriction[0];
                int y = restriction[1];

                int rootX = find(x);
                int rootY = find(y);

                // Would merging rootU and rootV
                // violate this restriction?
                if ((rootX == rootU && rootY == rootV) ||
                    (rootX == rootV && rootY == rootU)) {

                    canMerge = false;
                    break;
                }
            }

            // Merge the groups if no restriction is violated
            if (canMerge) {
                parent[rootU] = rootV;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}
