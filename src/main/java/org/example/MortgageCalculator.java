package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MortgageCalculator {
    private static final int months_A_Year= 12;

    public static void main(String[] args) {
        //Call scanner for user input
        Scanner scanner = new Scanner(System.in);

        //Mortgage Calculator equation
        //M = P * (i * i)^n / ((1 + i)^n)-1
        //We're going to use Math.pow for the exponents

        //First let's get the user to give us our P value
        System.out.println("Please enter total loan amount");
        double principal = scanner.nextDouble();
        //Now let's have them input our i value
        System.out.println("Enter yearly interest rate");
        double yearlyInterestRate = scanner.nextDouble();
        //Used int here because the number will not have a decimal
        System.out.println("Enter the amount of terms in years");
        int termsYear = scanner.nextInt();
        //This finds our n, and we use int here too
        float monthlyInterestRate = (float) (yearlyInterestRate / months_A_Year);
        int payments = termsYear * months_A_Year;
        //Mortgage Equation
        double monthlyPayment = principal * ((monthlyInterestRate * (Math.pow(1 + monthlyInterestRate, payments))) /
                ((Math.pow (1 + monthlyInterestRate, payments)) - 1));
        //Total interest equation (M*n)-P
        double totalInterest = (monthlyPayment * payments) - principal;
        //Print monthly payment
        System.out.println("Monthly payment:" + monthlyPayment);

        System.out.println("Total interest:" + totalInterest);
    }
}