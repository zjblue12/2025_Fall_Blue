package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

public class FutureValue {
    public static void main(String[] args) {
        //Call scanner for user input
        Scanner scanner = new Scanner(System.in);
        //Future Value calculator equation
        //FV = p * (1 + (r/365)) ^ (365 * t)
        //remember Math.pow for exponents

        //P value
        System.out.println("Please input your initial deposit amount:");
        double principal = scanner.nextDouble();
        //r value
        System.out.println("Now input your interest rate:");
        double interestRate = scanner.nextDouble();
        //t value
        System.out.println("How many years will the deposit earn interest?");
        int years = scanner.nextInt();
        //Days in a year
        int daysPerYear = 365;
        //total days per year
        int totalDays = daysPerYear * years;
        //Future Value Equation
        double futureValue = principal * Math.pow(1 + (interestRate / daysPerYear), daysPerYear * years);
        System.out.println("The future value is $" + futureValue + " in " + totalDays + " days");
        //Interest equation (FV - P)
        double totalInterest = futureValue - principal;
        System.out.println("Your total interest is: " + totalInterest);
    }
}
