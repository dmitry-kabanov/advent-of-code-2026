package com.dmitrykabanov;

import java.util.*;

public class Day01PartOneTask {
    public long getProductOfThreeMostFrequentIds(int[] ids) {
        var result = getThreeMostFrequentItems(ids);
        return getProduct(result);
    }

    public long getProductOfThreeLeastFrequentIds(int[] ids) {
        var result = getThreeLeastFrequentItems(ids);
        return getProduct(result);
    }

    public List<Integer> getThreeMostFrequentItems(int[] ids) {
        return getThreeIds(ids, "most");
    }

    public List<Integer> getThreeLeastFrequentItems(int[] ids) {
        return getThreeIds(ids, "least");
    }

    private List<Integer> getThreeIds(int[] ids, String type) {
        List<Integer> result = new ArrayList<>();

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i : ids) {
            if (!map.containsKey(i)) {
                map.put(i, 0);
            }
            int update = map.get(i) + 1;
            map.put(i, update);
        }

        assert("least".equals(type) || "most".equals(type));
        Comparator<Integer> comparator;
        if ("least".equals(type)) {
            comparator = Comparator.naturalOrder();
        } else {
            comparator = Comparator.reverseOrder();
        }

        var sortedMap = map.entrySet()
                .stream().sorted(Map.Entry.comparingByValue(comparator))
                .limit(3)
                .toList();

        for (var elem : sortedMap) {
            var key = elem.getKey();
            result.add(key);
        }

        return result;
    }

    private long getProduct(List<Integer> result) {
        long prod = 1;
        for (var elem : result) {
            prod *= elem;
        }

        return prod;
    }
}
