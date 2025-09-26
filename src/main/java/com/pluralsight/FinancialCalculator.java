package com.pluralsight;

import java.util.Scanner;

public class FinancialCalculator {
    public static void main(String[] args) {
        Scanner calculator = new Scanner(System.in);

        System.out.println("Please choose the calculator you want to use! \n 1. Mortgage Calculator \n 2. Future Value \n 3. Present value");
        System.out.print("Option: ");
        int option = calculator.nextInt();

        if (option == 1) {
            mortgageCalculator();
        } else if (option == 2) {
            futureValue();
        } else if (option == 3) {
            presentValue();
        } else {
            System.out.println("Option invalid: RESTART;");
        }
    }

        public static void mortgageCalculator() {
            Scanner calculator = new Scanner(System.in);
            // M = P × (i * (1 + i )^n / ( (1 + i)^n ) - 1)
            // Total Interest = (M×n)−P

            System.out.println("Hello, Welcome to your new mortgage application");
            System.out.print("Please enter your (P)RINCIPAL: ");
            double P = calculator.nextDouble();

            System.out.print("Please enter your (I)nterest rate: ");
            double I = calculator.nextDouble();
            double interestRate = (I / 100) / 12;

            System.out.print("Please enter your Loan Length(Y): ");
            int Y = calculator.nextInt();
            int Payment = Y * 12;

            double Mortgage = P * (interestRate * Math.pow(1 + interestRate, Payment)) / (Math.pow(1 + interestRate, Payment) - 1);
            double totalInterest = (Mortgage * Payment) - P;

            String monthlyPayment = String.format("$%.2f", Mortgage);
            String interest = String.format("$%.2f", totalInterest);

            System.out.println("Your monthly (M)ortgage is: $" + monthlyPayment);
            System.out.println("Your total payment is: $" + interest);
        }

        public static void futureValue(){
            Scanner calculator = new Scanner(System.in);
            // FV = P × (1 + (r / 365) )^(365 × t)
            // Total Interest Earned = FV - P

            System.out.println("Hello, I am happy to help. ");
            System.out.print("Please enter your Deposit(P): $");
            double P = calculator.nextDouble();

            System.out.print("Please enter your (I)nterest rate: % ");
            double I = calculator.nextDouble();
            double interestRate = (I / 100) / 365;

            System.out.print("Please enter desired Length(T): ");
            int T = calculator.nextInt();
            int Term = T * 365;
            double endingBalance = P * Math.pow(1 + interestRate, Term );

            System.out.printf("Your daily compounded interest is: $ " + String.format("%.2f", endingBalance));

        }

        public static void presentValue() {
            Scanner calculator = new Scanner(System.in);
            // FV/(1+r)^n

            System.out.println("Hello, Congratulation on your investment. ");
            System.out.print("Please enter your monthlyPayout(P): $");
            double P = calculator.nextDouble();

            System.out.print("Please enter your Expected (I)nterest rate: % ");
            double I = calculator.nextDouble();

            System.out.print("Please enter pay out Length(T): ");
            int T = calculator.nextInt();
            double balanceNeeded = P *(1 -(1/Math.pow(1+I , T)))/ I * (1 + I) ;

            System.out.printf("Your daily need an investment of: $ " + String.format("%.2f", balanceNeeded));

        }


    }

