package com.dmitrykabanov;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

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

    public int getLongestPathLength(String commandsString) {
        // We can sort with `Arrays.sort` and custom Comparator
        // only if we have a `Character[]` array, but not a `char[]` array.
        Character[] commands = new Character[commandsString.length()];
        int i = 0;
        for (var c : commandsString.toCharArray()) {
            commands[i] = c;
            i++;
        }

        Arrays.sort(commands, Comparator.comparingInt(Day02Task::getMaximalDistance));

        int distance = 0;
        for (char c: commands) {
            distance += getDistance(currentPosition, c);
            currentPosition = c;
        }

        return distance;
    }

    static int getMaximalDistance(char c) {
        if (c == 'r') {
            return -6;
        }
        return -colors.indexOf(c);
    }

    /**
     * Find the distance on a torus (colors are repeated infinitely).
     * @param c1 current color[
     * @param c2 next color
     * @return distance
     */
    static int getDistance(char c1, char c2) {
        int i1 = colors.indexOf(c1);
        int i2 = colors.indexOf(c2);
        if (i1 < i2) {
            return i2 - i1;
        }
        if (i1 > i2) {
            return 6 - i1 + i2;
        }
        else {
            return 6;
        }
    }

    private char currentPosition = 'r';
    private static final String colors = "roygbv";
}
