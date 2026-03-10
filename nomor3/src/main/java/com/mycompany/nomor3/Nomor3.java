/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.nomor3;

/**
 *
 * @author ASUS
 */

import java.util.Scanner;

public class Nomor3 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int accountNumber;
        int storedAccount = 12345;     // contoh data di ACCOUNTS
        String statusCode = "valid";   // status akun
        double amountOfSale;

        System.out.print("Masukkan account number: ");
        accountNumber = input.nextInt();

        // PRECONDITION 1
        if (accountNumber == storedAccount && statusCode.equals("valid")) {

            System.out.print("Masukkan amount of sale: ");
            amountOfSale = input.nextDouble();

            // POSTCONDITION 1
            System.out.println("Invoice dibuat:");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Amount of Sale: $" + amountOfSale);

        } else {

            // POSTCONDITION 2
            System.out.println("Error: Account tidak ditemukan atau status tidak valid.");

        }

    }
}
