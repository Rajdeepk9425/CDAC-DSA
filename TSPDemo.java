package in.blr.cdac.pgdac.July11;

import java.util.*;

public class TSPDemo {

	// Number of cities
    static int N = 4;

    // Distance matrix (symmetric for simplicity)
    static int[][] distance = {
        { 0, 10, 15, 20 },
        { 10, 0, 35, 25 },
        { 15, 35, 0, 30 },
        { 20, 25, 30, 0 }
    };

    // Function to find the minimum path cost using built-in permutations
    static int travellingSalesman(int start) {
        // Store all cities except the starting city
        List<Integer> cities = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            if (i != start)
                cities.add(i);
        }

        int minPath = Integer.MAX_VALUE;

        // Generate all permutations manually using recursion
        List<List<Integer>> allPermutations = generatePermutations(cities);

        // Evaluate each possible route
        for (List<Integer> route : allPermutations) {
            int currentCost = 0;
            int currentCity = start;

            for (int nextCity : route) {
                currentCost += distance[currentCity][nextCity];
                currentCity = nextCity;
            }

            // Return to start
            currentCost += distance[currentCity][start];
            minPath = Math.min(minPath, currentCost);
        }

        return minPath;
    }

    // Recursive method to generate all permutations of a list
    static List<List<Integer>> generatePermutations(List<Integer> cities) {
        List<List<Integer>> result = new ArrayList<>();
        permuteHelper(cities, 0, result);
        return result;
    }

    static void permuteHelper(List<Integer> arr, int start, List<List<Integer>> result) {
        if (start == arr.size() - 1) {
            result.add(new ArrayList<>(arr));
            return;
        }
        for (int i = start; i < arr.size(); i++) {
            Collections.swap(arr, start, i);
            permuteHelper(arr, start + 1, result);
            Collections.swap(arr, start, i); // backtrack
        }
    }

    public static void main(String[] args) {
        int startCity = 0;
        int minCost = travellingSalesman(startCity);
        System.out.println("Minimum cost of the tour = " + minCost);
    }
}
