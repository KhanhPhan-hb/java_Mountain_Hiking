/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package display;

import controllers.StudentController;
import java.util.Scanner;

/**
 *
 * @author PHAN HOA BAO KHANH
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentController studentList = new StudentController();
        Menu menu = new Menu(studentList);
        menu.printMenu();
    }
    
}
