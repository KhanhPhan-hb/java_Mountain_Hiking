/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controllers;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import model.Mountain;

/**
 *
 * @author PHAN HOA BAO KHANH
 */
public class MountainController {
     private final String pathFile = "MountainList.csv";
     private List<Mountain> MountainList;
     public MountainController() {
        this.MountainList = new ArrayList<>();
        readFromFile();
    }
    public Mountain get(String mountainCode){
        for (Mountain mountain : MountainList) {
            if (mountain.getMountainCode().equalsIgnoreCase(mountainCode)) {
                return mountain;
            }
        }
        return null;
    }
    public boolean isValidMountainCode(String mountainCode){
        for (Mountain m : MountainList) {   
        if (m.getMountainCode().equalsIgnoreCase(mountainCode)) {
            return true;
        }
    }
    return false;
        
    }
    public Mountain dataToObject(String text) {
        String[] data = text.split(",");
        if (data.length == 4) {
            try {

                String mountainCode = data[0].trim();
                String mountainName = data[1].trim();
                String province = data[2].trim();
                String description = data[3].trim().replaceAll("[\\r\\n]+", " ");

                return new Mountain(mountainCode, mountainName, province, description);
            } catch (Exception e) {
                System.out.println("Error parsing data: " + e.getMessage());
            }
        } else {
            System.out.println("Invalid data format. Expected 4 fields.");
        }
       
        return null;

    }
    public void readFromFile() {
        MountainList.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(this.pathFile))) {
            String line;
            
            br.lines();
            while ((line = br.readLine()) != null) {
                
                String[] data = line.split(",", -1);
                Mountain mountain = new Mountain(data[0], data[1], data[2], data[3]);
                MountainList.add(mountain);
            }
        } catch (IOException e) {
            System.out.println("Error reading MountainController from file.");
        }
    }
    public String getMountain(String mountainCode) {
        Mountain mountain = get(mountainCode);
        return (mountain != null) ? mountain.getMountain() : "Unknown Mountain";
    }
    public void showAll(){
         
         
        System.out.println("------Mountain List------");
        
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        
       
        for(Mountain m : MountainList){
            String desc = m.getDescription().replaceAll("[\\r\\n]+", " ");
            System.out.printf("%-5s | %-20s | %-12s | %-80s%n",
                    m.getMountainCode(),m.getMountain(),m.getProvince(),m.getDescription());
        }
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
         
         if(MountainList.isEmpty()){
            System.out.println("no MountainController found");
            return;
        }
    }
    
    
   
}
