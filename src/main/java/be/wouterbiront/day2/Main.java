package be.wouterbiront.day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        Path path = Path.of("src/main/resources/day2/day2.txt");
        String programString;

        try {
            programString = Files.readString(path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        String pattern = "roygbv";
        char[] program = programString.toCharArray();
        char current = 'r';
        int distance = 0;

        for (char next : program) {
            int indexCurrent = pattern.indexOf(current);
            int indexNext = pattern.indexOf(next);

            if (indexNext > indexCurrent) {
                distance += indexNext - indexCurrent;
            }

            if (indexNext == indexCurrent) {
                distance += 6;
            }

            if (indexNext < indexCurrent) {
                distance += 6 - indexCurrent + indexNext;
            }

            current = next;
        }

        System.out.println("Distance: " + distance);
    }
}
