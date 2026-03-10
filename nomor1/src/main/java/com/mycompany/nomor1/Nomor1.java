/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.nomor1;

/**
 *
 * @author ASUS
 */

import java.util.Scanner;

public class Nomor1 {

    public static void main(String[] args) { 

        Scanner input = new Scanner(System.in);

        double a, b, c;
        double max;

        System.out.print("Masukkan sisi a: ");
        a = input.nextDouble();

        System.out.print("Masukkan sisi b: ");
        b = input.nextDouble();

        System.out.print("Masukkan sisi c: ");
        c = input.nextDouble();

        // cek jika ada nilai <= 0
        if (a <= 0 || b <= 0 || c <= 0) {
            System.out.println("Tidak ada segitiga dapat dibangun");
        }
        else {

            // cari sisi terbesar
            max = Math.max(a, Math.max(b, c));

            // cek aturan segitiga
            if (max >= (a + b + c - max)) {
                System.out.println("Tidak ada segitiga dapat dibangun");
            }

            // sama sisi
            else if (a == b && b == c) {
                System.out.println("Segitiga Sama Sisi (Equilateral)");
            }

            // siku-siku
            else if (a*a + b*b == c*c || a*a + c*c == b*b || b*b + c*c == a*a) {
                System.out.println("Segitiga Siku-Siku (Right Triangle)");
            }

            // sama kaki
            else if (a == b || b == c || a == c) {
                System.out.println("Segitiga Sama Kaki (Isosceles)");
            }

            // segitiga bebas
            else {
                System.out.println("Segitiga Bebas");
            }
        }

    }
}
