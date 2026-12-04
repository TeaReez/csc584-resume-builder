/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.csc584.model;

/**
 *
 * @author User
 */
public class ResumeBean {

    private String name;
    private String studentId;
    private String email;
    private String programCode;
    private String careerObjective;
    private double cgpa;
    private double yearsOfExperience;
    private String technicalSkill;
    private int numOfTechnicalSkill;
    private boolean available;

    public ResumeBean() {
    }

    public ResumeBean(String name, String studentId, String email, String programCode,
            String careerObjective, double cgpa, double yearsOfExperience,
            String technicalSkill, int numOfTechnicalSkill, boolean available) {
        this.name = name;
        this.studentId = studentId;
        this.email = email;
        this.programCode = programCode;
        this.careerObjective = careerObjective;
        this.cgpa = cgpa;
        this.yearsOfExperience = yearsOfExperience;
        this.technicalSkill = technicalSkill;
        this.numOfTechnicalSkill = numOfTechnicalSkill;
        this.available = available;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getProgramCode() {
        return programCode;
    }

    public void setProgramCode(String programCode) {
        this.programCode = programCode;
    }

    public String getCareerObjective() {
        return careerObjective;
    }

    public void setCareerObjective(String careerObjective) {
        this.careerObjective = careerObjective;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    public double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getTechnicalSkill() {
        return technicalSkill;
    }

    public void setTechnicalSkill(String technicalSkill) {
        this.technicalSkill = technicalSkill;
    }

    public int getNumOfTechnicalSkill() {
        return numOfTechnicalSkill;
    }

    public void setNumOfTechnicalSkill(int numOfTechnicalSkill) {
        this.numOfTechnicalSkill = numOfTechnicalSkill;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double calculateStrength_0515() {
        int L1 = 5;
        int L2 = 1;

        double base = 50 + (L1 * 5);
        double experience = yearsOfExperience * 5;
        double skill = numOfTechnicalSkill * (L2 + 2);
        double total = base + experience + skill;

        if (total > 100) {
            total = 100.0;
        } else if (total < 0) {
            total = 0.0;
        }

        return total;
    }
}
 