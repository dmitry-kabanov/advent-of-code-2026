package com.dmitrykabanov;

import java.util.*;

public class Day01PartOneTask {
    public List<Integer> getThreeMostFrequentItems(int[] arr) {
        List<Integer> result = new ArrayList<>();

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (!map.containsKey(arr[i])) {
                map.put(arr[i], 0);
            }
            map.put(arr[i], map.get(arr[i]) + 1);
        }

        var sortedMap = map.entrySet()
                .stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .toList();

        for (var elem : sortedMap) {
            var key = elem.getKey();
            result.add(key);
        }

        return result;
    }


    public List<Integer> getThreeLeastFrequentItems(int[] arr) {
        List<Integer> result = new ArrayList<>();

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (!map.containsKey(arr[i])) {
                map.put(arr[i], 0);
            }
            map.put(arr[i], map.get(arr[i]) + 1);
        }

        var sortedMap = map.entrySet()
                .stream().sorted(Map.Entry.comparingByValue())
                .limit(3)
                .toList();

        for (var elem : sortedMap) {
            var key = elem.getKey();
            result.add(key);
        }

        return result;
    }

    public long getProductOfThreeMostFrequentIds(int[] ids) {
        var result = getThreeMostFrequentItems(ids);
        long prod = 1;
        for (var elem : result) {
            prod *= elem;
        }

        return prod;
    }

    public long getProductOfThreeLeastFrequentIds(int[] ids) {
        var result = getThreeLeastFrequentItems(ids);
        long prod = 1;
        for (var elem : result) {
            prod *= elem;
        }

        return prod;
    }
}
