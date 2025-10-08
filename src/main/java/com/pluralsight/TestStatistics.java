package com.pluralsight;

import java.util.Arrays;  // Needed for sorting the array

public class TestStatistics {
    public static void main(String[] args) {

        // 1. Create an array of 10 test scores
        double[] scores = {88, 72, 95, 67, 81, 90, 74, 100, 69, 85};

        // 2. Calculate sum and find high and low in one pass
        double sum = 0;
        double high = scores[0];
        double low = scores[0];

        for (double s : scores) {
            sum += s;               // add to total sum
            if (s > high) high = s; // update high if current score is greater
            if (s < low) low = s;   // update low if current score is smaller
        }

        // 3. Compute average
        double average = sum / scores.length; // average formula using sum and count

        // 4. Compute median
        double[] sorted = Arrays.copyOf(scores, scores.length); // copy before sorting
        Arrays.sort(sorted); // sort ascending; median needs sorted data

        double median;
        int n = sorted.length;
        if (n % 2 == 1) {
            // odd length: middle element
            median = sorted[n / 2];
        } else {
            // even length: average of two middle elements
            median = (sorted[n / 2 - 1] + sorted[n / 2]) / 2.0;
        }

        // 5. Print results
        System.out.println("Scores: " + Arrays.toString(scores));
        System.out.println("Average: " + average);
        System.out.println("High score: " + high);
        System.out.println("Low score: " + low);
        System.out.println("Median: " + median);

        // 6. Bonus: show difference between average and median
        System.out.println("Difference (average - median): " + (average - median));
    }


}
