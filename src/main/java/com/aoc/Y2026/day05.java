package com.aoc.Y2026;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.Instant;
import java.util.*;

public class day05 {

    private static final Logger logger = LogManager.getLogger(day05.class);
    private static final ArrayList<String> buttons = new ArrayList<>();

    public static void main(String[] args) {
        logger.info("Start Day 5");
        var startTimer = Instant.now();
        File input = new File("src/main/resources/Y2026/day05.in");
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
                buttons.addAll(Arrays.stream(input.nextLine().split(" ")).toList());
            }
        } catch (FileNotFoundException e) {
            logger.error("File not found");
            throw new RuntimeException(e);
        }
    }

    private static void part1(){
        Set<Long> res = new HashSet<>();
        res.add(0L);
        ArrayList<String> start = new ArrayList<>(buttons.stream().filter(b -> b.matches("\\[\\d]") || b.matches("\\[0->\\d]")).toList());
        HashSet<String> perm = new HashSet<>();
        for(String s : start){
            perm.add(s);
            for(String s2 : buttons){
                perm.add(s + " " + s2);
                for (String s3 : buttons){
                    perm.add(s +" " +s2 + " " +s3);
                }
            }
        }

        for (String t : perm){
            String[] test = t.split(" ");
            String result = test[0].length() == 3 ? test[0].substring(1,2) : calc("0", test[0]);
            if (test.length == 2) result = calc(result, test[1]);
            if (test.length == 3) result = calc(calc(result, test[1]),test[2]);
            res.add(Long.parseLong(result));
        }
        logger.info("Part 1 : {}", res.stream().reduce(Long::sum).toString()); //14845
    }

    private static void part2(){
        Set<String> res = new HashSet<>();
        res.add("0");
        Queue<String> toCalc = new PriorityQueue<>(buttons.stream().filter(b -> b.matches("\\[\\d]") || b.matches("\\[0->\\d]")).map(s -> calc("0",s)).toList());
        while(!toCalc.isEmpty()){
            String value = toCalc.poll();
            for(String button : buttons){
                String result = calc(value, button);
                if(result.length() <= 4 && !res.contains(result)){
                    res.add(result);
                    toCalc.add(result);
                }
            }
        }
        logger.info("Part 2 : {}", res.stream().map(Long::parseLong).reduce(Long::sum)); // 42224328
    }

    public static String calc(String in, String op) {
        String res = "0";
        if (op.length() == 3) res = in.equals("0") ? String.valueOf(op.charAt(1)) : in + op.charAt(1) ;
        else if (op.charAt(1) == '*') res = String.valueOf((Long.parseLong(in) * Long.parseLong(op.substring(2,3))));
        else if (op.charAt(1) == '/') res = String.valueOf(Long.parseLong(in) / Long.parseLong(op.substring(2,3)));
        else if (op.charAt(2) == '-') res = in.replace(op.charAt(1), op.charAt(4));
        else if (op.charAt(1) == 'o') res = Long.toString(Long.parseLong(in, 10), 8);
        else if (in.length() > 1) res = in.substring(0, in.length() - 1);
        return res;
    }
}
