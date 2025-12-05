/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Validator;

/**
 *
 * @author PHAN HOA BAO KHANH
 */
public interface Acceptable {
    public final String STUDENT_ID = "^[CcDdHhSsQq][Ee]\\d{6}$";
    public final String NAME_VALID = "^.{2,25}$";
    public final String DOUBLE_VALID = "^[+-]?([0-9]*[.])?[0-9]+$";
    public final String INTEGER_VALID = "\\d+";
    public final String PHONE_VALID = "^\\d{10}$"; 
    public final String VIETTEL_VALID = "^(086|098|039|096|097|039|038|037|036|035|034|033|032)\\d{7}$";
    public final String VNPT_VALID = "^(081|082|083|084|085|088|091|094)\\d{7}$";
    public final String MOBIFONE_VALID = "^(089|090|093|070|079|077|076|078)\\d{7}$";
    public final String EMAIL_VALID = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
    //public final String DOB_VALID = "^(0[1-9]|[12][0-9]|3[01])\\/(0[1-9]|1[0-2])\\/([0-9]{4})$";
    
    public static boolean isValid(String data, String pattern){
        return data.matches(pattern);
    }
}
