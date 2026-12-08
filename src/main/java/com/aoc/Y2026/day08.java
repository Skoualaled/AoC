package com.aoc.Y2026;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.Instant;
import java.util.Scanner;

public class day08 {

    private static final Logger logger = LogManager.getLogger(day08.class);
    private static String seed = "";
    private static int pwdStart = 0;
    private static int pwdLength = 0;
    public static void main(String[] args) {
        logger.info("Start Day 8");
        var startTimer = Instant.now();
        File input = new File("src/main/resources/Y2026/day08.in");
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
               String line = input.nextLine();
               if(line.matches("Seed: .*")) seed = line.substring(6);
               if(line.matches("Password start: .*")) pwdStart = Integer.parseInt(line.substring(16));
               if(line.matches("Password length: .*")) pwdLength= Integer.parseInt(line.substring(17));
            }
        } catch (FileNotFoundException e) {
            logger.error("File not found");
            throw new RuntimeException(e);
        }
    }

    private static void part1(){
        int step = 1;
        StringBuilder pwd = new StringBuilder();
        pwd.append(seed);
        while(pwd.length()< pwdStart+pwdLength){
            StringBuilder copy = new StringBuilder(pwd.substring(step-1, step*2-1));
            copy.reverse();
            pwd.append(copy);
            step++;
        }
        logger.info("Part 1 : {}", pwd.subSequence(pwdStart-1, pwdStart+pwdLength-1));
    }

    private static void part2(){
        long res = 0L;
        logger.info("Part 2 : {}",res);
    }

}
