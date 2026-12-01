package be.wouterbiront.day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        Path path = Path.of("src/main/resources/day1/day1.txt");
        int[] idList;

        try {
            idList = Files.readAllLines(path)
                    .stream()
                    .mapToInt(Integer::parseInt)
                    .sorted()
                    .toArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        int count = 1;
        int current = idList[0];
        int[] topAmountList = new int[]{0, 0, 0};
        int[] topIdList = new int[]{0, 0, 0};


        // TODO: fix bugs: overwriting top 3 and never evaluating last group.

        for (int i = 1; i < idList.length; i++) {
            if (current == idList[i]) {
                count++;
            } else {
                for (int j = 0; j < topAmountList.length; j++) {
                    if (count > topAmountList[j]) {
                        topAmountList[j] = count;
                        topIdList[j] = current;

                        break;
                    }
                }

                current = idList[i];
                count = 1;
            }
        }

        long result = (long) topIdList[0] * topIdList[1] * topIdList[2];

        System.out.println(result);
    }
}