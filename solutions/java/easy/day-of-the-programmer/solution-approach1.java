// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/day-of-the-programmer/problem?isFullScreen=true
// Problem     Day of the Programmer
// Difficulty  Easy
// Subdomain   Implementation
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-18, 04:34 p.m.
// ──────────────────────────────────────────────────

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

class Result {

    /*
     * Complete the 'dayOfProgrammer' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts INTEGER year as parameter.
     */

    public static String dayOfProgrammer(int year) {
    // Write your code here
    if(year == 1918){
        return "26.09.1918";
    }
    if(year%4==0){
        if(year>1918){
            if(year%100==0){
            if(year%400==0){
                 return "12.09." + String.valueOf(year);
            }
            else{
                 return "13.09." + String.valueOf(year);
            }
        }
        else{
            return "12.09." + String.valueOf(year);
        }
        }
        else{
            return "12.09." + String.valueOf(year);
        }
        
    }else{
        return "13.09." + String.valueOf(year);
    }
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int year = Integer.parseInt(bufferedReader.readLine().trim());

        String result = Result.dayOfProgrammer(year);

        bufferedWriter.write(result);
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
