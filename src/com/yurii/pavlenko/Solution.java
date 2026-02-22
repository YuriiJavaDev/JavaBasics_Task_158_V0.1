package com.yurii.pavlenko;

/**
 * Iterates through all constants of the DayOfWeek enum.
 */
public class Solution {
    public static void main(String[] args) {

        DayOfWeek[] days = DayOfWeek.values();

        for (int i = 0; i < days.length; i++) {
            System.out.println(days[i]);
        }
    }
}