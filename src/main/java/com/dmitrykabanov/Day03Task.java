package com.dmitrykabanov;

import java.util.List;

public class Day03Task {
    public int getCountOfSquares(List<String> map, boolean accountForRotations) {
        int countOfSquares = 0;
        final int M = map.size();
        final int N = map.getFirst().length();
        char[][] grid = new char[M][N];
        for (int i = 0; i < M; i++) {
            grid[i] = map.get(i).toCharArray();
        }

        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                if (grid[i][j] == '#') {
                    if (accountForRotations) {
                        countOfSquares += getCountOfRotatedSquares(grid, i, j);
                    }
                    else {
                        countOfSquares += getCountOfSquares(grid, i, j);
                    }
                }
            }
        }

        return countOfSquares;
    }

    private int getCountOfSquares(char[][] grid, int i, int j) {
        int M = grid.length;
        int N = grid[0].length;

        int count = 0;
        for (int d = 1; d < Math.min(M - i, N - j); d++) {
            if (hasSquareInCorners(grid, i, j, d)) {
                count++;
            }
        }
        return count;
    }

    private boolean hasSquareInCorners(char[][] map, int i, int j, int d) {
        return map[i][j] == '#' && map[i + d][j] == '#' && map[i][j + d] == '#' && map[i + d][j + d] == '#';
    }

    private int getCountOfRotatedSquares(char[][] grid, int i, int j) {
        // We need to check for squares using L1 distance instead of Linf distance.
        final int M = grid.length;
        final int N = grid[0].length;

        int count = 0;
        for (int d = 1; d < M; d++) {
            // We need to check for squares using L1 distance instead of Linf distance.
            for (int k = 1; k <= Math.min(M - i, d); k++) {
                int ell = d - k;
                if (j + ell < N && i + ell < M && j - k >= 0 && i + k + ell < M && j - k + ell >= 0) {
                    if (grid[i + k][j + ell] == '#' && grid[i + ell][j - k] == '#' && grid[i + k + ell][j - k + ell] == '#') {
                        count++;
                    }
                }
            }
        }

        return count;
    }
}
