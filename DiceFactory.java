// Chris Lewis
// Midterm Program Project - Dice Roller

import java.util.Random;

public class DiceFactory {

    private int myNumberOfDice, myNumberOfRolls, myNumberOfSides;

    // Array that stores how many times each dice sum happened
    private int[] mySumRolls;

    /**
     * The rollDice method simulates rolling numberOfDice with numberOfSides the numberOfRolls times.
     * The method doesn't return anything.
     * @param numberOfRolls - the number of times the dice are to be rolled.
     * @param numberOfSides - the number of sides for each die.
     * @param numberOfDice - the number of dice to be rolled.
     */
    public void rollDice(int numberOfRolls, int numberOfSides, int numberOfDice) {
        myNumberOfRolls = numberOfRolls;
        myNumberOfSides = numberOfSides;
        myNumberOfDice = numberOfDice;

        Random rand = new Random();

        // Zero-based dice:
        // Example: 2 six-sided dice roll from 0 to 5 each.
        // Possible internal sums are 0 to 10.
        int largestSum = numberOfDice * (numberOfSides - 1);

        mySumRolls = new int[largestSum + 1];

        for (int roll = 0; roll < numberOfRolls; roll++) {
            int sum = 0;

            for (int die = 0; die < numberOfDice; die++) {
                sum = sum + rand.nextInt(numberOfSides);
            }

            mySumRolls[sum]++;
        }
    }

    /**
     * The getResults method builds a String showing the results of the last simulation.
     * @return - the String containing the results of the simulation.
     */
    public String getResults() {
        if (mySumRolls == null) {
            return "";
        }

        StringBuilder results = new StringBuilder();

        for (int i = 0; i < mySumRolls.length; i++) {
            int realSum = i + myNumberOfDice;

            if (realSum < 10) {
                results.append(" ");
            }

            results.append(realSum);
            results.append(") ");
            results.append(mySumRolls[i]);
            results.append("\n");
        }

        return results.toString();
    }

    /**
     * Return an int array with the results of the last simulation.
     * @return int array with the results of the last simulation.
     */
    public int[] getResultsArray() {
        if (mySumRolls == null) {
            return null;
        }

        return mySumRolls.clone();
    }
}