package com.dmitrykabanov;

import java.util.List;

public class Day03Task {
    public int getCountOfSquares(List<String> map) {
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
                    for (int d = 1; d < Math.min(M - i, N - j); d++) {
                        if (hasSquareInCorners(grid, i, j, d)) {
                            countOfSquares++;
                        }
                    }
                }
            }
        }

        return countOfSquares;
    }

    private boolean hasSquareInCorners(char[][] map, int i, int j, int d) {
        return map[i][j] == '#' && map[i + d][j] == '#' && map[i][j + d] == '#' && map[i + d][j + d] == '#';
    }

    public int getCountOfRotatedSquares(List<String> map) {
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
                    for (int d = 1; d < M; d++) {
                        countOfSquares += countRotatedSquareInCorners(grid, i, j, d);
                    }
                }
            }
        }

        return countOfSquares;
    }

    private int countRotatedSquareInCorners(char[][] map, int i, int j, int d) {
        // We need to check for squares using L1 distance instead of Linf distance.
        final int M = map.length;
        final int N = map[0].length;

        int count = 0;
        for (int k = 1; k <= Math.min(M - i, d); k++) {
            int ell = d - k;
            if (j + ell < N && i + ell < M && j - k >= 0 && i + k + ell < M && j - k + ell >= 0) {
                if (map[i + k][j + ell] == '#' && map[i + ell][j - k] == '#' && map[i + k + ell][j - k + ell] == '#') {
                    count++;
                }
            }
        }
        return count;
    }
}
