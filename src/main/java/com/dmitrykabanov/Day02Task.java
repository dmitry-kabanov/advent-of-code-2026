package com.dmitrykabanov;

public class Day02Task {

    public int getPathLength(String commands) {
        if ("".equals(commands)) {
            return 0;
        }

        char[] buffer = "roygbv".toCharArray();
        final int n = buffer.length;

        int pathLength = 0;

        int i = 0;
        for (char c : commands.toCharArray()) {
            char waypoint = buffer[(++i) % n];
            int count = 1;
            while (c != waypoint) {
                count++;
                waypoint = buffer[(++i) % n];
            }
            pathLength += count;
        }

        return pathLength;
    }
}
