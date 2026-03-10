/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tugas;

/**
 *
 * @author ASUS
 */

import java.util.Scanner;

public class Tugas {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        int computerAmount;
        int peripheral;
        int serviceTime;
        boolean dropOff;

        double baseFee = 0;
        double additionalFee = 0;
        double total;

        System.out.print("Jumlah komputer: ");
        computerAmount = input.nextInt();

        System.out.print("Jumlah peripheral: ");
        peripheral = input.nextInt();

        System.out.print("Jam service (0-23): ");
        serviceTime = input.nextInt();

        System.out.print("Customer drop off & pick up? (true/false): ");
        dropOff = input.nextBoolean();

        if (computerAmount == 1 || computerAmount == 2) {
            baseFee = 50;
            additionalFee = 0;
        } 
        else if (computerAmount >= 3 && computerAmount <= 10) {                                                                                                                                                                                                                                
            baseFee = 100;
            additionalFee = 10 * peripheral;
        } 
        else if (computerAmount > 10) {
            baseFee = 500;
            additionalFee = 10 * peripheral;
        }

        if (serviceTime < 9 || serviceTime > 17) {
            baseFee = baseFee * 2;
        }

        total = baseFee + additionalFee;

        if (dropOff == true) {
            total = total / 2;
        }

        System.out.println("Total biaya servis = $" + total);
    }
}
