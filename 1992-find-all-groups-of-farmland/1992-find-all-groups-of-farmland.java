class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        boolean[][] visited = new boolean[m][n];

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1 && !visited[i][j]) {

                    int r2 = i;
                    int c2 = j;

                    // Find right boundary
                    while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                        c2++;
                    }

                    // Find bottom boundary
                    while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                        r2++;
                    }

                    // Mark entire rectangle as visited
                    for (int x = i; x <= r2; x++) {
                        for (int y = j; y <= c2; y++) {
                            visited[x][y] = true;
                        }
                    }

                    ans.add(new int[]{i, j, r2, c2});
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}