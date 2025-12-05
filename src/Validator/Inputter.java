/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Validator;

import java.util.Scanner;

/**
 *
 * @author PHAN HOA BAO KHANH
 */
public class Inputter {
     private static Scanner sc = new Scanner(System.in);

    
    public static int inputInt(String mess) {
        while (true) {
            String temp = inputString(mess);
            if (Acceptable.isValid(temp, Acceptable.INTEGER_VALID)) {
                return Integer.parseInt(temp);
            }
            System.out.println(" Invalid integer. Please enter again.");
        }
    }

    
    public static double inputDouble(String mess) {
        while (true) {
            String temp = inputString(mess);
            if (Acceptable.isValid(temp, Acceptable.DOUBLE_VALID)) {
                return Double.parseDouble(temp);
            }
            System.out.println(" Invalid number. Please enter again.");
        }
    }

    
    public static String inputString(String mess) {
        System.out.println(mess);
        return sc.nextLine().trim();
    }

    
    
}
