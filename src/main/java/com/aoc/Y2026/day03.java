package com.aoc.Y2026;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.Instant;
import java.util.*;

public class day03 {

    private static final Logger logger = LogManager.getLogger(day03.class);
    private static final ArrayList<Point> treesL = new ArrayList<>();
    private static final HashMap<Integer, ArrayList<Integer>> trees = new HashMap<>();
    private static int resp1 = 0;
    public static void main(String[] args) {
        logger.info("Start Day 3");
        var startTimer = Instant.now();
        File input = new File("src/main/resources/Y2026/day03.in");
        readFile(input);
        part1();
        part2();
        var endTimer = Instant.now();
        logger.info("Execution time: {} ms", Duration.between(startTimer, endTimer).toMillis());
    }

    private static void readFile(File file) {
        try {
            Scanner input = new Scanner(file);
            int x = 0;
            while (input.hasNext()) {
                char[] line = input.nextLine().toCharArray();
                for (int y = 0; y < line.length ; y++) {
                    if(line[y]=='#'){
                        Point np = new Point(x,y);
                        treesL.add(np);
                       if(trees.containsKey(x)) trees.get(x).add(y);
                       else {
                           ArrayList<Integer> newY = new ArrayList<>();
                           newY.add(y);
                           trees.put(x, newY);
                       }
                    };
                }
                x++;
            }
        } catch (FileNotFoundException e) {
            logger.error("File not found");
            throw new RuntimeException(e);
        }
    }

    private static void part1(){
        for(int x : trees.keySet()){
            if(trees.get(x).size()<2) continue;
            ArrayList<Integer> lastingY = new ArrayList<>(trees.get(x));
            while (lastingY.size()>1){
                int curY = lastingY.getFirst();
                for(int nextY : lastingY.subList(1,lastingY.size())){
                    int size = nextY - curY;
                    if (!trees.containsKey(x+size)) continue;
                    if (trees.get(x+size).contains(nextY) && trees.get(x+size).contains(curY)) {
                        //logger.info("X1 : {} - Y1 : {} - X2 : {} - Y2 : {}", x, curY, x + size, nextY);
                        resp1+=1;
                    }
                }
                lastingY.removeFirst();
            }
        }
        logger.info("Part 1 : {}", resp1);
    }

    private static void part2(){
        long res = 0L;
        for(Point p1 : treesL){
            for(Point p2 : treesL.stream().filter(p -> p.y > p1.y && p.x > p1.x).toList()){
                if (check_square(p1,p2)) res+=1;
            }
        }
        logger.info("Part 2 : {}", res+resp1);
    }
    public record Point(int x, int y){};

    private static boolean check_square(Point p1, Point p2){
        int dx = p2.x - p1.x;
        int dy = p2.y - p1.y;
        return trees.containsKey(p1.x-dy) && trees.get(p1.x-dy).contains(p1.y+dx)
                && trees.containsKey(p2.x-dy) && trees.get(p2.x-dy).contains(p2.y+dx);
    }
}
