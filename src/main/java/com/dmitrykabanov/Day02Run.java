package com.dmitrykabanov;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day02Run {
    public static void main(String[] args) {
        File inputFile = new File("inputs/input02.txt");

        String commands;
        try (Scanner scanner = new Scanner(inputFile)) {
            commands = scanner.nextLine();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        var task = new Day02Task();
        System.out.println(task.getPathLength(commands));

        System.out.println(task.getLongestPathLength(commands));
    }
}
