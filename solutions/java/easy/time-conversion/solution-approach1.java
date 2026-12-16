// ──────────────────────────────────────────────────
// Link        https://www.hackerrank.com/challenges/time-conversion/problem?isFullScreen=true
// Problem     Time Conversion
// Difficulty  Easy
// Subdomain   Warmup
// Platform    HackerRank
// Language    java
// Status      Accepted
// Submitted   2026-12-16, 09:22 p.m.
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
     * Complete the 'timeConversion' function below.
     *
     * The function is expected to return a STRING.
     * The function accepts STRING s as parameter.
     */

    public static String timeConversion(String s) {
    // Write your code here
    String sectionCal=s.substring(s.length()-2);
    String hourCal=s.substring(0,2);
    String minOut=s.substring(2,8);
    
    if(sectionCal.equals("AM")){
        if(hourCal.equals("12")){
            hourCal = "00";
        }     
    }
    else if(sectionCal.equals("PM")){
        if(!hourCal.equals("12")){
             int hour = Integer.parseInt(hourCal);
              hourCal = String.valueOf(hour + 12);
        }
    }
    return hourCal+minOut;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String s = bufferedReader.readLine();

        String result = Result.timeConversion(s);

        bufferedWriter.write(result);
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
