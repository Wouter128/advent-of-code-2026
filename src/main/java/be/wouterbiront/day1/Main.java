package be.wouterbiront.day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Path path = Path.of("src/main/resources/day1/day1.txt");
        List<Integer> idList;

        try {
            idList = Files.readAllLines(path)
                    .stream()
                    .map(Integer::parseInt)
                    .sorted()
                    .toList();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Map<Integer, Integer> frequencies = new HashMap<>();

        for (Integer currentId : idList) {
            frequencies.merge(currentId, 1, Integer::sum);
        }

        long result = frequencies.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue()) // remove reversed() to get lowest 3
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);

        System.out.println(result);
    }
}