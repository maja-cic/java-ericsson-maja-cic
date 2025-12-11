package com.example.helloworld;

// New feature, sa metodom
public class ArmstrongBrojevi {
    public static boolean isArmstrong(int number) {
        int tempNumber, digit, digitCubeSum;
        tempNumber = number;
        digitCubeSum = 0;
        while (tempNumber != 0) {
            /* On each iteration, remainder is powered by thetempNumber of digits n
             */
            digit = tempNumber % 10;
            //sum of cubes of each digits is equal to thetempNumber itself
            digitCubeSum = digitCubeSum + digit * digit * digit;
            tempNumber = tempNumber / 10;
        }
        //check giventempNumber and digitCubeSum is equal to or not
        if (digitCubeSum == number)
            return true;
        else
            return false;
    }

    public static void main(String[] args) {

        System.out.println("\nArmstrongovi brojevi u ovom zadatku se izračunavaju uvijek preko kubova znamenik.\nTo nisu pravi.\n");
        int limit = 20000;
        if (limit <1) {
            System.out.println("Limit mora biti veći od nule.");
            System.exit(0);
        }
        System.out.println("Armstrongovi brojevi između 1 i "+ limit+ " su:");
        for (int inputNumber = 0; inputNumber < limit; inputNumber++) {
            if (isArmstrong(inputNumber))
                System.out.println(inputNumber + " je Armstrong broj");
        }
    }
}
