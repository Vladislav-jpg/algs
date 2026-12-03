package com.labs;

import java.util.ArrayList;
import java.util.List;


public class chapter11 {

    static final int INF = Integer.MAX_VALUE;

    // Задание 1: Реализовать метод ближнего соседа для решения задачи TSP
    static String nearestNeighbor(int[][] distanceMatrix, int startCity) {
        int cityCount = distanceMatrix.length;
        boolean[] visitedCities = new boolean[cityCount];
        List<Integer> route = new ArrayList<>();

        int currentCity = startCity;
        route.add(currentCity);
        visitedCities[currentCity] = true;
        int totalCost = 0;

        for (int step = 1; step < cityCount; step++) {
            int nextCity = -1;
            int minDistance = INF;

            for (int candidateCity = 0; candidateCity < cityCount; candidateCity++) {
                if (!visitedCities[candidateCity] && distanceMatrix[currentCity][candidateCity] < minDistance) {
                    minDistance = distanceMatrix[currentCity][candidateCity];
                    nextCity = candidateCity;
                }
            }

            if (nextCity == -1 || minDistance >= INF) {
                return "Маршрут не найден";
            }

            route.add(nextCity);
            visitedCities[nextCity] = true;
            totalCost += minDistance;
            currentCity = nextCity;
        }

        if (distanceMatrix[currentCity][startCity] >= INF) {
            return "Нет возврата в стартовую вершину";
        }

        totalCost += distanceMatrix[currentCity][startCity];
        route.add(startCity);
        return "Маршрут: " + route + " | Длина пути: " + totalCost;
    }

    // Задание 2: Реализовать метод последовательного включения для решения задачи TSP
    static String sequentialInsertion(int[][] distanceMatrix, int startCity) {
        int cityCount = distanceMatrix.length;
        boolean[] includedCities = new boolean[cityCount];
        List<Integer> cycle = new ArrayList<>();

        cycle.add(startCity);
        includedCities[startCity] = true;

        int secondCity = -1;
        int minSecondDistance = INF;
        for (int candidateCity = 0; candidateCity < cityCount; candidateCity++) {
            if (candidateCity != startCity && distanceMatrix[startCity][candidateCity] < minSecondDistance) {
                minSecondDistance = distanceMatrix[startCity][candidateCity];
                secondCity = candidateCity;
            }
        }

        if (secondCity == -1 || minSecondDistance >= INF) {
            return "Маршрут не найден";
        }

        cycle.add(secondCity);
        includedCities[secondCity] = true;

        while (cycle.size() < cityCount) {
            int bestCity = -1;
            int bestPosition = -1;
            int bestIncrease = INF;

            for (int candidateCity = 0; candidateCity < cityCount; candidateCity++) {
                if (includedCities[candidateCity]) {
                    continue;
                }

                for (int position = 0; position < cycle.size(); position++) {
                    int fromCity = cycle.get(position);
                    int toCity = cycle.get((position + 1) % cycle.size());

                    int oldEdge = distanceMatrix[fromCity][toCity];
                    int firstPart = distanceMatrix[fromCity][candidateCity];
                    int secondPart = distanceMatrix[candidateCity][toCity];

                    if (oldEdge >= INF || firstPart >= INF || secondPart >= INF) {
                        continue;
                    }

                    int costIncrease = firstPart + secondPart - oldEdge;
                    if (costIncrease < bestIncrease) {
                        bestIncrease = costIncrease;
                        bestCity = candidateCity;
                        bestPosition = position + 1;
                    }
                }
            }

            if (bestCity == -1) {
                return "Маршрут не найден";
            }

            cycle.add(bestPosition, bestCity);
            includedCities[bestCity] = true;
        }

        int totalCost = 0;
        for (int index = 0; index < cycle.size(); index++) {
            int fromCity = cycle.get(index);
            int toCity = cycle.get((index + 1) % cycle.size());
            totalCost += distanceMatrix[fromCity][toCity];
        }

        List<Integer> closedRoute = new ArrayList<>(cycle);
        closedRoute.add(startCity);
        return "Маршрут: " + closedRoute + " | Длина пути: " + totalCost;
    }

    public static void main(String[] args) {
        int[][] distanceMatrix = {
                {0,  20, 42, 35, 28},
                {20, 0,  30, 34, 15},
                {42, 30, 0,  12, 25},
                {35, 34, 12, 0,  18},
                {28, 15, 25, 18, 0}
        };

        int startCity = 0;

        // Задание 1: Метод ближнего соседа
        System.out.println("1. Метод ближнего соседа -> " + nearestNeighbor(distanceMatrix, startCity));

        // Задание 2: Метод последовательного включения
        System.out.println("2. Метод последовательного включения -> " + sequentialInsertion(distanceMatrix, startCity));


    }
}