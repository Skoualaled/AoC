package com.aoc.Y2026;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.Instant;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class day04 {

    private static final Logger logger = LogManager.getLogger(day04.class);
    private static final ArrayList<String> barcodes = new ArrayList<>();
    private static final ArrayList<Character> instructions = new ArrayList<>(List.of('r', 'o', 'y', 'g', 'b', 'v'));

    public static void main(String[] args) {
        logger.info("Start Day 4");
        var startTimer = Instant.now();
        File input = new File("src/main/resources/Y2026/day04.in");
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
                barcodes.add(input.nextLine());
            }
        } catch (FileNotFoundException e) {
            logger.error("File not found");
            throw new RuntimeException(e);
        }
    }

    private static void part1(){
        long res =0L;
        for(String barcode : barcodes){
            if(barcode.matches("\\?*[roygbv]?\\?*")) {
                res += 1;
                continue;
            }
            HashSet<String> possibilites = new HashSet<>();
            for (int i = 0; i < barcode.length()+1; i++) {
                possibilites.addAll(calcInstr("", barcode.substring(0, i)));
            }
            possibilites.remove("");
            long min = 10L;
            Pattern pattern = Pattern.compile(barcode.replace("?", "[roygbv]{1}"));
            for(String test : possibilites){
                int rep = barcode.length() / test.length() *2;
                String repT = test.repeat(rep).substring(0,barcode.length());
                Matcher matcher = pattern.matcher(repT);
                if(matcher.find() && test.length() < min) {
                    min = test.length();
                }
            }
            res+=min;
        }
        logger.info("Part 1 : {}", res);
    }

    private static HashSet<String> calcInstr(String calc, String reste) {
        HashSet<String> res = new HashSet<>();
        if (reste.isEmpty()){
            res.add(calc);
        } else {
            char test = reste.charAt(0);
            if (test != '?') res.addAll(calcInstr(calc + test, reste.substring(1)));
            else {
                for (char c : instructions) {
                    res.addAll(calcInstr(calc + c, reste.substring(1)));
                }
            }
        }
        return res;
    }

    private static void part2(){
        long res = 0L;
        logger.info("Part 2 : {}", res);
    }

}
