package com.dmitrykabanov;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day01PartOneRun {
    public static void main(String[] args) {
        File input = new File("inputs/input01.txt");

        List<Integer> idsList = new ArrayList<>();
        try (Scanner scanner = new Scanner(input)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                int id = Integer.parseInt(line);
                idsList.add(id);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        int[] ids = idsList.stream().mapToInt(e -> e).toArray();

        var task = new Day01PartOneTask();
        System.out.println(task.getProductOfThreeMostFrequentIds(ids));
        System.out.println(task.getProductOfThreeLeastFrequentIds(ids));
    }
}
