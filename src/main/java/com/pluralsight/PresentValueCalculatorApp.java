package com.pluralsight;

import java.util.Scanner;

public class PresentValueCalculatorApp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char isRunning = 'y';
        do{
            System.out.print("Enter monthly payout: ");
            int monthlyPayout = input.nextInt();

            System.out.print("Expected interest rate: ");
            double monthlyRate = input.nextDouble()/100/12;

            System.out.print("Enter years to pay out: ");
            int payOutYears = input.nextInt();

            double annuity = getAnnuity(monthlyPayout, monthlyRate, payOutYears);

            System.out.printf("Your present value for a %d years annuity would be %.2f.", payOutYears, annuity);
            System.out.println();

            System.out.print("Do you want to continue? (y/n) ");
            isRunning = input.next().charAt(0);



        } while(isRunning == 'y');
    }

    private static double getAnnuity(int monthlyPayout, double monthlyRate, int payOutYears) {
        double annuity = monthlyPayout * (1 - Math.pow(1 + monthlyRate, -payOutYears * 12)) / monthlyRate;
        return annuity;
    }




}


