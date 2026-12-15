
class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    int r1 = i;
                    int c1 = j;

                    int r2 = i;
                    int c2 = j;

                    // Find the bottom-right corner
                    while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                        r2++;
                    }

                    while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                        c2++;
                    }

                    result.add(new int[]{r1, c1, r2, c2});

                    // Mark the entire group as visited
                    for (int row = r1; row <= r2; row++) {
                        for (int col = c1; col <= c2; col++) {
                            land[row][col] = 0;
                        }
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
