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
                    }
                }
                x++;
            }
        } catch (FileNotFoundException e) {
            logger.error("File not found");
            throw new RuntimeException(e);
        }
    }

    private static void part1(){
        for(Point p1 : treesL){
            for(Point p2 : treesL.stream().filter(p -> p.y == p1.y && p.x > p1.x).toList()){
                if (check_square(p1,p2)) resp1+=1;
            }
        }
        logger.info("Part 1 : {}", resp1);
    }

    private static void part2(){
        long res = 0L;
        for(Point p1 : treesL){
            for(Point p2 : treesL.stream().filter(p -> p.y > p1.y && p.x > p1.x).toList()){
                if (check_rotated_square(p1,p2)) res+=1;
            }
        }
        logger.info("Part 2 : {}", res+resp1);
    }
    public record Point(int x, int y){}

    private static boolean check_square(Point p1, Point p2){
        int dist = p2.x - p1.x;
        Point p3 = new Point(p1.x, p1.y+dist );
        Point p4 = new Point(p1.x+dist,p1.y+dist );
        return treesL.contains(p3) && treesL.contains(p4);
    }

    private static boolean check_rotated_square(Point p1, Point p2){
        int dx = p2.x - p1.x;
        int dy = p2.y - p1.y;
        Point p3 = new Point(p1.x-dy, p1.y+dx );
        Point p4 = new Point(p2.x-dy,p2.y+dx );
        return treesL.contains(p3) && treesL.contains(p4);
    }
}
