package be.itlg.labo02;

import java.util.Scanner;

public class Conversion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println(" pression (bar) :");
        double pression = sc.nextDouble();
        double psi = pression * 14.5038;
        System.out.println(pression * 14.5038);

        System.out.println(" Température en °c : ");
        double celsius = sc.nextDouble();
        double fahradeit = celsius * 9 / 5 + 32;
        double kelvin = celsius + 273.15;
        System.out.println(celsius * 9 / 5 + 32);
        System.out.println(celsius + 273.15);


    }
}

