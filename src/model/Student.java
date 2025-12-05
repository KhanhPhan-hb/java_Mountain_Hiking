/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import Validator.Acceptable;
import java.io.Serializable;

/**
 *
 * @author PHAN HOA BAO KHANH
 */
public class Student implements Serializable, Acceptable {

    private static final long serialVersionUID = 1L;
    private String id;
    private String name;
    private String phone;
    private String email;
    private String mountainCode;
    private double tutionFee;
    //private String dob;

    public Student() {
    }

    public Student(String id, String name, String phone, String email, String mountainCode) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.mountainCode = mountainCode;
        this.tutionFee = 6000000;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        String[] words = name.split(" ");
        String re = "";
        for (String x : words) {
            re += x.substring(0, 1).toUpperCase() + x.substring(1);
            re += " ";
        }
        return re.trim();
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMountainCode() {
        return mountainCode;
    }

    public void setMountainCode(String mountainCode) {
        this.mountainCode = mountainCode;
    }

    public double getTutionFee() {
        double defaultF = 6000000;
        if (Acceptable.isValid(getPhone(), Acceptable.VIETTEL_VALID) || Acceptable.isValid(getPhone(), Acceptable.VNPT_VALID)) {
            return defaultF * 0.65;
        }
        return defaultF;
    }

    public void setTutionFee(double tutionFee) {
        this.tutionFee = tutionFee;
    }

    @Override
    public String toString() {
        return String.format("%-12s | %-20s | %-12s | %-8s | %-10.0f \n", getId().toUpperCase(), getName(), getPhone(), getMountainCode(), getTutionFee());
    }

}
