package com.pluralsight;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int [] testScores = {85, 96, 87, 91, 100, 70, 98, 95, 89, 75};

        int highScore = testScores[0];
        for (int number : testScores) {  // getting each number in the array
            if (number > highScore) {          // if number is greater than max update to new max
                highScore = number;
            }
        }
        System.out.println("High score: " + highScore);

        int lowScore = testScores[0];
        for (int number : testScores) {
            if (number < lowScore) {
                lowScore = number;
            }
        }
        System.out.println("Low score: " + lowScore);

        int sum = 0;
        for (int number : testScores) {
            sum += number;             // adding all the numbers together
            }
        double average = (double) sum / testScores.length;
        System.out.println("Average: " + average);

    }
}