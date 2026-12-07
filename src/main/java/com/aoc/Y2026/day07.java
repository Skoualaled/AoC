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

public class day07 {

    private static final Logger logger = LogManager.getLogger(day07.class);
    private static final HashMap<String, Position> grid = new HashMap<>();
    private static final ArrayList<Vecteur> vectors = new ArrayList<>();
    private static final ArrayList<Center> centers = new ArrayList<>();
    private static final Pattern loc = Pattern.compile("([A-Z]+) is at (\\d+),(\\d+)");
    private static final Pattern vec = Pattern.compile("([A-Z]+) is ([+-]\\d+),([+-]\\d+) from ([A-Z]+)");
    private static final Pattern cen = Pattern.compile("([A-Z]+) is between ([A-Z]+) and ([A-Z]+)");

    public static void main(String[] args) {
        logger.info("Start Day 7");
        var startTimer = Instant.now();
        File input = new File("src/main/resources/Y2026/day07.in");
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
                Matcher mLoc = loc.matcher(line);
                Matcher mVec = vec.matcher(line);
                Matcher mCen = cen.matcher(line);
                if(mLoc.find()){
                    Position newLoc = new Position(Integer.parseInt(mLoc.group(2)),  Integer.parseInt(mLoc.group(3)));
                    grid.put(mLoc.group(1), newLoc);
                }else if(mVec.find()){
                    Vecteur newVec = new Vecteur(mVec.group(1),mVec.group(4), Integer.parseInt(mVec.group(2)),  Integer.parseInt(mVec.group(3)));
                    vectors.add(newVec);
                }else if(mCen.find()){
                    Center newCen = new Center(mCen.group(1), mCen.group(2),mCen.group(3));
                    centers.add(newCen);
                }
            }
        } catch (FileNotFoundException e) {
            logger.error("File not found");
            throw new RuntimeException(e);
        }
    }

    private static void part1(){
        while(!vectors.isEmpty() && !centers.isEmpty()){
            for(Vecteur v : vectors.stream().filter(v -> grid.containsKey(v.end)).toList()){
                Position newPos = new Position( grid.get(v.end).x+v.dx, grid.get(v.end).y+v.dy);
                grid.put(v.loc, newPos);
                vectors.remove(v);
            }
            for(Center c : centers.stream().filter(c -> grid.containsKey(c.start) && grid.containsKey(c.end)).toList()){
                Position newPos = new Position( (grid.get(c.start).x+grid.get(c.end).x) /2
                                              , (grid.get(c.start).y+grid.get(c.end).y) /2);
                grid.put(c.loc, newPos);
                centers.remove(c);
            }
            if(vectors.stream().filter(v -> grid.containsKey(v.end)).toList().isEmpty()
            && centers.stream().filter(c -> grid.containsKey(c.start) && grid.containsKey(c.end)).toList().isEmpty()) break; // Position impossible à déterminer
        }
        logger.info("Part 1 : {}", grid.get("SHOVEL"));
    }

    private static void part2(){
        long res = 0L;
        logger.info("Part 2 : {}", res);
    }

    private record Position(int x, int y){}
    private record Vecteur(String loc, String end,int dx, int dy){}
    private record Center(String loc, String start,String end){}

}
