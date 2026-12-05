package com.dmitrykabanov;

public class Day03Task {
    public int getCountOfSquares(String[] map) {
        int countOfSquares = 0;
        final int M = map.length;
        final int N = map[0].length();
        char[][] grid = new char[M][N];
        for (int i = 0; i < M; i++) {
            grid[i] = map[i].toCharArray();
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
        return map[i][j] == '#' && map[i+d][j] == '#' && map[i][j+d] == '#' && map[i+d][j+d] == '#';
    }
}
