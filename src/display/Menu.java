/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package display;

import Validator.Acceptable;
import Validator.Inputter;
import controllers.MountainController;
import controllers.StudentController;
import java.util.Scanner;
import model.Student;

/**
 *
 * @author PHAN HOA BAO KHANH
 */
public class Menu {

    private StudentController studentList;

    Menu(StudentController studentList) {
        this.studentList = studentList;
    }

    public static void printMenu() {

        System.out.println("1. New Registration ");
        System.out.println("2. Update Registration ");
        System.out.println("3. Display Registered List ");
        System.out.println("4. Delete Registration ");
        System.out.println("5. Search Participants by Name ");
        System.out.println("6. Filter Data by Campus");
        System.out.println("7. Statistics of Registration Numbers by Location ");
        System.out.println("8. Show student not fee");
        System.out.println("9. Save Data to File ");
        System.out.println("10. Exit ");
        int choice;
        StudentController student = new StudentController();
        MountainController moutain = new MountainController();
        do {

            choice = Inputter.inputInt("Enter your choice: ");
            switch (choice) {
                case 1:

                    Student newStudent = new Student();
                    student.addStudent(newStudent);
                    break;
                case 2:
                    Student s = new Student();

                    student.update();

                    break;
                case 3:
                    moutain.showAll();
                    student.showAll();
                    break;
                case 4:
                    
                    student.delete();

                    break;
                case 5:
                    String ch_NA = Inputter.inputString("Enter student name to search: ");
                    student.searchByName(ch_NA);
                    break;
                case 6:
                    String checkCampus = Inputter.inputString("Enter Campus Code(SE,DE,HE,CE,QE): ");
                    student.filterByCampusCode(checkCampus.toUpperCase());
                    break;
                case 7:
                    student.statisticalizeByMountainPeak();
                    break;
                case 8:
                    student.showStudentNotFee();
                    break;
                case 9:
                    student.saveToFile();
                    break;
                case 10:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");

            }

        } while (choice != 9);

    }

}
