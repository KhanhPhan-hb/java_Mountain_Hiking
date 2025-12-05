/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import Validator.Acceptable;
import Validator.Inputter;
import controllers.MountainController;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import model.Student;

import java.util.ArrayList;
import static java.util.Collections.list;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import static javax.swing.UIManager.get;
import model.Mountain;

/**
 *
 * @author PHAN HOA BAO KHANH
 */
public class StudentController implements Acceptable {

    private ArrayList<Student> StudentList = new ArrayList<>();
    private String filePath = "students.dat";
    public boolean isSaved;

    public StudentController() {
        super();
    }

    public void addStudent(Student student) {
        loadFromFile();
        String id = "", name = "", phone = "", email = "", mountainCode = "";
        //check format and duplicated id, name, phone, email if it exist 

        //check format and duplicated id
        boolean validID = false;
        while (!validID) {
            id = Inputter.inputString("Enter ID Student: ").toUpperCase().trim();
            if (!Acceptable.isValid(id, Acceptable.STUDENT_ID)) {
                System.out.println("Invalid ID Student format! ID Student must be start with 2 letters and 6 numbers(e.g., SE123456)");
                continue;
            }
            validID = true;
            for (Student stu : StudentList) {
                if (stu.getId().equals(id)) {
                    System.out.println("ID student '" + id + "' already exists. Please enter a different ID.");
                    validID = false;
                    break;
                }
            }
        }

        //check name
        boolean validName = false;
        while (!validName) {
            name = Inputter.inputString("Enter Name Student: ").trim();
            if (!Acceptable.isValid(name, Acceptable.NAME_VALID)) {
                System.out.println("Invalid Name Student format! Name must contain only letters and spaces, with each word capitalized (e.g., John Smith)");
                continue;
            }
            String[] words = name.split(" ");
            String capitalizedName = "";
            for (String word : words) {
                if (!word.isEmpty()) {
                    capitalizedName += word.substring(0, 1).toUpperCase() + word.substring(1) + " ";
                }
            }
            capitalizedName = capitalizedName.trim();
            name = capitalizedName.toString().trim();
            validName = true;
        }

        //check phone number
        boolean validPhone = false;
        while (!validPhone) {
            phone = Inputter.inputString("Enter Phone Student: ").trim();
            if (!Acceptable.isValid(phone, Acceptable.PHONE_VALID)) {
                System.out.println("Invalid phone format! please try again.");
                continue;
            }
            if (!(Acceptable.isValid(phone, Acceptable.VIETTEL_VALID)
                    || Acceptable.isValid(phone, Acceptable.VNPT_VALID)
                    || Acceptable.isValid(phone, Acceptable.MOBIFONE_VALID))) {
                System.out.println("Invalid format, please try again!");
                continue;
            }
            validPhone = true;
            for (Student stu : StudentList) {
                if (stu.getPhone().equals(phone)) {
                    System.out.println("Phone number '" + phone + "' already exists. Please enter a different number.");
                    validPhone = false;
                    break;
                }
            }
        }

        //check email
        boolean validEmail = false;
        while (!validEmail) {
            email = Inputter.inputString("Enter Email Student: ").trim();
            if (!Acceptable.isValid(email, Acceptable.EMAIL_VALID)) {
                System.out.println("Invalid email format! please try again");
                continue;
            }
            validEmail = true;
            for (Student stu : StudentList) {
                if (stu.getEmail().equals(email)) {
                    System.out.println("Email '" + email + "' already exists. Please enter a different email.");
                    validEmail = false;
                    break;
                }
            }
        }

        //check mountain code
        MountainController checkMountainCode = new MountainController();
        boolean validMountain = false;
        while (!validMountain) {
            mountainCode = Inputter.inputString("Enter Mountain Code: ").toUpperCase().trim();
            if (!checkMountainCode.isValidMountainCode(mountainCode)) {
                System.out.println("Mountain code does not exist!");
                continue;
            }
            validMountain = true;
        }

        StudentList.add(new Student(id, name, phone, email, mountainCode));
        System.out.println("Student registered successfully!");

        saveToFile();
    }

    public void update() {
        Inputter inputter = new Inputter();
        Scanner sc = new Scanner(System.in);

        String id = inputter.inputString("Enter Student Code to update: ").toUpperCase().trim();

        Student x = searchById(id);

        if (x == null) {
            System.out.println("This student has not registered yet.");
            return;
        }

        System.out.println("Leave blank to keep old information.");

        //  UPDATE NAME
        System.out.print("Enter new Name: ");
        String newName = sc.nextLine().trim();
        if (!newName.isEmpty()) {
            if (Acceptable.isValid(newName, Acceptable.NAME_VALID)) {
                String[] words = newName.split("\\s+");
                String capitalizedName = "";
                for (String word : words) {
                    capitalizedName += word.substring(0, 1).toUpperCase()
                            + word.substring(1).toLowerCase() + " ";
                }
                x.setName(capitalizedName.trim());

            } else {
                System.out.println("Invalid name format. Keeping old name.");
            }
        }

        //UPDATE PHONE
        System.out.print("Enter new Phone Number: ");
        String newPhone = sc.nextLine().trim();
        if (!newPhone.isEmpty()) {

            if (!Acceptable.isValid(newPhone, Acceptable.PHONE_VALID)
                    || !(Acceptable.isValid(newPhone, Acceptable.VIETTEL_VALID)
                    || Acceptable.isValid(newPhone, Acceptable.VNPT_VALID)
                    || Acceptable.isValid(newPhone, Acceptable.MOBIFONE_VALID))) {

                System.out.println("Invalid phone format. Keeping old phone.");

            } else {
                boolean duplicate = false;
                for (Student s : StudentList) {
                    if (!s.getId().equalsIgnoreCase(x.getId())
                            && s.getPhone().equals(newPhone)) {
                        duplicate = true;
                        break;
                    }
                }

                if (!duplicate) {
                    x.setPhone(newPhone);
                } else {
                    System.out.println("Phone number already exists. Keeping old phone.");
                }
            }
        }

        //UPDATE EMAIL
        System.out.print("Enter new Email: ");
        String newEmail = sc.nextLine().trim();
        if (!newEmail.isEmpty()) {

            if (!Acceptable.isValid(newEmail, Acceptable.EMAIL_VALID)) {
                System.out.println("Invalid email format. Keeping old email.");
            } else {
                boolean duplicate = false;
                for (Student s : StudentList) {
                    if (!s.getId().equalsIgnoreCase(x.getId())
                            && s.getEmail().equalsIgnoreCase(newEmail)) {
                        duplicate = true;
                        break;
                    }
                }

                if (!duplicate) {
                    x.setEmail(newEmail);
                } else {
                    System.out.println("Email already exists. Keeping old email.");
                }
            }
        }

        //UPDATE MOUNTAIN CODE
        System.out.print("Enter new Mountain Peak Code: ");
        String newMountainCode = sc.nextLine().trim().toUpperCase();
        if (!newMountainCode.isEmpty()) {

            MountainController mountainController = new MountainController();

            if (mountainController.isValidMountainCode(newMountainCode)) {
                x.setMountainCode(newMountainCode);
            } else {
                System.out.println("Invalid mountain code. Keeping old mountain.");
            }
        }

        saveToFile();
        System.out.println("Student updated successfully!");
    }

    public void showAll() {
        //show list all student had been saved in file
        loadFromFile();
        System.out.println("-------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-12s | %-20s | %-12s | %-7s | %-10s \n", "Student ID", "Name", "Phone", "Mountain", "Fee");
        //System.out.println();
        System.out.println("-------------------------------------------------------------------------------------------------------------------");
        for (Student s : StudentList) {
            System.out.println(s);
            System.out.println("------------------------------------------------------------------------------------------------------------------");

        }
        if (StudentList.isEmpty()) {
            System.out.println("No students have registered yet.");
            return;
        }

        saveToFile();
    }

    public void delete() {
        loadFromFile();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter Student ID to Delete: ");
            String id = sc.nextLine().toUpperCase().trim();

            Student foundStudent = null;

            for (Student s : StudentList) {
                if (s.getId().equalsIgnoreCase(id)) {
                    foundStudent = s;
                    break;
                }
            }

            if (foundStudent == null) {
                System.out.println("This student has not registered yet. Please try again!");
                continue;
            }

            System.out.println("Student Details:");
            System.out.println("--------------------------------------------------------------------");
            System.out.println("Student ID   : " + foundStudent.getId());
            System.out.println("Name         : " + foundStudent.getName());
            System.out.println("Phone        : " + foundStudent.getPhone());
            System.out.println("Mountain     : " + foundStudent.getMountainCode());
            System.out.println("Fee          : " + foundStudent.getTutionFee());
            System.out.println("--------------------------------------------------------------------");

            System.out.print("Are you sure you want to delete this registration? (Y/N): ");
            String c = sc.nextLine().trim().toUpperCase();

            if (c.equals("Y")) {
                StudentList.remove(foundStudent);
                saveToFile();
                System.out.println("The registration has been successfully deleted.");
            } else {
                System.out.println("Delete canceled.");
            }

            break;
        }
    }

    public Student searchById(String id) {
        for (Student student : StudentList) {
            if (student.getId().equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }

    public void searchByName(String name) {

        boolean found = false;
        for (Student s : StudentList) {
            if (s.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(s);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students found with that name.");
        }
    }

    public List<Student> filterByCampusCode(String campusCode) {
        loadFromFile();
        List<Student> newList = new ArrayList<>();
        for (Student s : StudentList) {
            if (s.getId().toUpperCase().startsWith(campusCode)) {
                newList.add(s);
            }
        }
        if (newList.isEmpty()) {
            System.out.println("No students have registered under this campus.");
        } else {
            for (Student S : newList) {
                System.out.println(S);
            }
        }
        return newList;
    }

    public void statisticalizeByMountainPeak() {
        MountainController mountains = new MountainController();

        Map<String, Integer> studentCount = new HashMap<>();
        Map<String, Double> totalFee = new HashMap<>();

        for (Student s : StudentList) {
            if (s != null) {
                String mountainCode = s.getMountainCode();
                double fee = s.getTutionFee();

                studentCount.put(mountainCode, studentCount.getOrDefault(mountainCode, 0) + 1);
                totalFee.put(mountainCode, totalFee.getOrDefault(mountainCode, 0.0) + fee);
            }
        }
        System.out.printf("%-20s | %-15s | %-15s%n", "Peak Name", "Participants", "Tot\n"
                + "al Fee (VND)");
        System.out.println("------------------------------------------------------");

        for (String code : studentCount.keySet()) {
            Mountain mountain = mountains.get(code);
            if (mountain != null) {
                System.out.printf("%-20s | %-15d | %-15.2f%n",
                        mountain.getMountain(), studentCount.get(code), totalFee.get(code));
            }
        }
    }

    public void showStudentNotFee() {
        loadFromFile();
        System.out.printf("%-12s | %-20s | %-12s | %-7s | %-10s \n", "Student ID", "Name", "Phone", "Mountain", "Fee");

        for (Student s : StudentList) {
            if (!Acceptable.isValid(s.getPhone(), Acceptable.VIETTEL_VALID)
                    || !Acceptable.isValid(s.getPhone(), Acceptable.VNPT_VALID)) {
                System.out.println(s);
            }
        }
    }

    public void showMountainsWithoutStudents() {
        loadFromFile(); // load danh sách sinh viên

        MountainController mountainController = new MountainController();
        List<Mountain> mountainList = new ArrayList<>();

        // Lấy toàn bộ núi
        try {
            java.lang.reflect.Field field = MountainController.class.getDeclaredField("MountainList");
            field.setAccessible(true);
            mountainList = (List<Mountain>) field.get(mountainController);
        } catch (Exception e) {
            System.out.println("Cannot access mountain list.");
            return;
        }

        // Tập hợp các mountainCode đã được đăng ký
        List<String> registeredMountainCodes = new ArrayList<>();
        for (Student s : StudentList) {
            registeredMountainCodes.add(s.getMountainCode());
        }

        System.out.println("------ Mountains with NO Students Registered ------");
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("%-5s | %-22s | %-15s | %-30s%n",
                "Code", "Mountain", "Province", "Description");
        System.out.println("--------------------------------------------------------------------------");

        boolean found = false;

        for (Mountain m : mountainList) {
            if (!registeredMountainCodes.contains(m.getMountainCode())) {
                System.out.printf("%-5s | %-22s | %-15s | %-30s%n",
                        m.getMountainCode(),
                        m.getMountain(),
                        m.getProvince(),
                        m.getDescription());
                found = true;
            }
        }

        if (!found) {
            System.out.println("✅ All mountains already have students registered.");
        }

        System.out.println("--------------------------------------------------------------------------");
    }

    /*public void sortByFeeAscending() {
        loadFromFile(); 

        if (StudentList.isEmpty()) {
            System.out.println("No students to sort.");
            return;
        }

        StudentList.sort((s1, s2)
                -> Double.compare(s1.getTutionFee(), s2.getTutionFee())
        );

        System.out.println("------ Sort by Fee (Ascending) ------");
        showAll(); 
    }

    public void sortByFeeDescending() {
        loadFromFile(); 

        if (StudentList.isEmpty()) {
            System.out.println("No students to sort.");
            return;
        }

        StudentList.sort((s1, s2)
                -> Double.compare(s2.getTutionFee(), s1.getTutionFee())
        );

        System.out.println("------ Sort by Fee (Descending) ------");
        showAll(); 
    }*/

 /*public void searchByBirthYear() {
    loadFromFile();

    if (StudentList.isEmpty()) {
        System.out.println("No students in the list.");
        return;
    }

    String year = Inputter.inputString("Enter birth year to search (yyyy): ").trim();

    boolean found = false;

    for (Student s : StudentList) {
        if (s.getDob().endsWith(year)) { // vd: 12/10/2004
            System.out.println("Student found:");
            System.out.println(s);
            found = true;
        }
    }

    if (!found) {
        System.out.println("No student found with this birth year.");
    }
}*/
 /*public void searchByBirthYear() {
    loadFromFile();

    if (StudentList.isEmpty()) {
        System.out.println("No students in the list.");
        return;
    }

    String year = Inputter.inputString("Enter birth year to search (yyyy): ").trim();

    boolean found = false;

    for (Student s : StudentList) {
        if (s.getDob().endsWith(year)) { // vd: 12/10/2004
            System.out.println("Student found:");
            System.out.println(s);
            found = true;
        }
    }

    if (!found) {
        System.out.println("No student found with this birth year.");
    }
}*/
 /* public void searchByPhone() {
    loadFromFile(); // ✅ load dữ liệu mới nhất

    if (StudentList.isEmpty()) {
        System.out.println("No students in the list.");
        return;
    }

    String phone = Inputter.inputString("Enter phone number to search: ").trim();

    boolean found = false;

    for (Student s : StudentList) {
        if (s.getPhone().equals(phone)) {
            System.out.println("Student found:");
            System.out.println(s);
            found = true;
        }
    }

    if (!found) {
        System.out.println("No student found with this phone number.");
    }
}*/
    public void loadFromFile() {
        File file = new File(filePath);
        if (!file.exists()) {
            StudentList = new ArrayList<>();
            System.out.println("No previous student data file found. Starting with empty list.");
            return;
        }

        try ( ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            ArrayList<Student> loadedStudents = (ArrayList<Student>) ois.readObject();
            StudentList.clear();
            StudentList.addAll(loadedStudents);
            System.out.println("Student data loaded successfully!");
        } catch (IOException e) {
            System.err.println("Error reading student data: " + e.getMessage());
            e.printStackTrace();
            StudentList = new ArrayList<>();
        } catch (ClassNotFoundException e) {
            System.err.println("Error: Student data format is invalid. " + e.getMessage());
            e.printStackTrace();
            StudentList = new ArrayList<>();
        }
    }

    public void saveToFile() {
        try ( FileOutputStream fileOut = new FileOutputStream(filePath);  ObjectOutputStream objectOut = new ObjectOutputStream(fileOut)) {

            objectOut.writeObject(StudentList);
            System.out.println("students data have been saved.");

        } catch (IOException e) {
            System.out.println("Error saving student data: " + e.getMessage());
        }

    }
}
