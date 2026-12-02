package com.aoc.Y2026;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.Instant;
import java.util.*;

public class day02 {

    private static final Logger logger = LogManager.getLogger(day02.class);
    private static String instructions;
    private static final HashMap<Character, Integer> waypoints = new HashMap<>(Map.of('r', 6, 'o', 1, 'y', 2, 'g', 3, 'b', 4, 'v', 5));


    public static void main(String[] args) {
        logger.info("Start Day 1");
        var startTimer = Instant.now();
        File input = new File("src/main/resources/Y2026/day02.in");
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
                instructions = input.nextLine();
            }
        } catch (FileNotFoundException e) {
            logger.error("File not found");
            throw new RuntimeException(e);
        }
    }

    private static void part1(){
        long res = solve(instructions);
        logger.info("Part 1 : {}", res);
    }

    private static void part2(){
        HashMap<Character, Integer> count = new HashMap<>();
        for(Character c : instructions.toCharArray()){
            count.merge(c,1,Integer::sum);
        }
        logger.info(count.toString());
        StringBuilder orderedInstruction = new StringBuilder();
        orderedInstruction.repeat("r", count.getOrDefault('r',0));
        orderedInstruction.repeat("v", count.getOrDefault('v',0));
        orderedInstruction.repeat("b", count.getOrDefault('b',0));
        orderedInstruction.repeat("g", count.getOrDefault('g',0));
        orderedInstruction.repeat("y", count.getOrDefault('y',0));
        orderedInstruction.repeat("o", count.getOrDefault('o',0));
        String newInstr = orderedInstruction.toString();
        long res = solve(newInstr);
        logger.info("Part 2 : {}", res);
    }

    private static long solve(String instr){
        long res = 0L;
        char posC = 'r';
        for (int i =0; i< instr.length();i++){
            char next = instr.charAt(i);
            if (i == 0) {
                res += waypoints.get(next);
            }
            else{
                int newVal = (6-(waypoints.get(posC) - waypoints.get(next)))%6;
                newVal = newVal == 0 ? 6 : newVal;
                res += newVal;
            }
            posC = next;
        }
        return res;
    }

}
