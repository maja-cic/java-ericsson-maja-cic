package com.example.helloworld;

public class ArmstrongBr {
    public static void main(String[] args) {
        int tempNumber, digit, digitCubeSum;
        System.out.println("\nArmstrongovi brojevi u ovom zadatku se izračunavaju uvijek preko kubova znamenki.\nTo nisu pravi.\n");
        for (int inputNumber = 0; inputNumber < 9999; inputNumber++) {
            tempNumber = inputNumber;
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
            if (digitCubeSum == inputNumber)
                System.out.println(inputNumber + " is an Armstrong Number");
        }
    }
}
