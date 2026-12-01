package com.aoc.Y2026;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


import java.io.File;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.Instant;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;


public class day01 {

    private static final Logger logger = LogManager.getLogger(day01.class);
    private static final ArrayList<Integer> crates = new ArrayList<>();

    public static void main(String[] args) {
        logger.info("Start Day 1");
        var startTimer = Instant.now();
        File input = new File("src/main/resources/Y2026/day01.in");
        readFile(input);
        part1();
        part2();
        var endTimer = Instant.now();
        logger.info("Execution time: {} ms", Duration.between(startTimer, endTimer).toMillis());
    }

    private static void readFile(File file) {
        try {
            Scanner input = new Scanner(file);
            while (input.hasNext()) {
                Integer data = Integer.valueOf(input.nextLine());
                crates.add(data);
            }
        } catch (FileNotFoundException e) {
            logger.error("File not found");
            throw new RuntimeException(e);
        }
    }

    private static void part1(){
        long res = 0L;
        Map<Integer, Integer> commons = crates.stream().reduce(
                new HashMap<>(),
                (hashMap, e) -> {
                    hashMap.merge(e, 1, Integer::sum);
                    return hashMap;
                },
                (m, m2) -> {
                    m.putAll(m2);
                    return m;
                }
        );
        List<Integer> top = commons.entrySet().stream()
                .sorted(Comparator.comparing(Map.Entry::getValue))
                .map(Map.Entry::getKey)
                .toList();

        int size = top.size();
        res = (long) top.getLast() * top.get(size-2) * top.get(size-3);

        logger.info("Part 1 : {}", res);
    }


    private static void part2(){
        long max = 0;
        logger.info("Part 2 : {}", max);
    }

}
