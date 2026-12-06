package com.dmitrykabanov;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day03Run {
    public static void main(String[] args) {
        File inputFile = new File("inputs/input03.txt");

        List<String> map = new ArrayList<>();
        try (Scanner scanner = new Scanner(inputFile)) {
            while (scanner.hasNextLine()) {
                map.add(scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        String[] mapString = map.toArray(String[]::new);

        var task = new Day03Task();
        System.out.println(task.getCountOfSquares(mapString));

        System.out.println(task.getCountOfRotatedSquares(mapString));
    }
}
