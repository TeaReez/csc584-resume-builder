/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.csc584.controller;

import com.csc584.model.ResumeBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

public class ResumeController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();

        // L1 = 5, L2 = 1 (from ID ending in 0515)
        int maxEdits = 5 + 5; // 10 edits allowed
        Integer editCount = (Integer) session.getAttribute("editCount");
        if (editCount == null) {
            editCount = 0;
        }

        if (editCount >= maxEdits) {
            out.println("<!DOCTYPE html><html><body>");
            out.println("<h3>You have reached your edit limit for this session!</h3>");
            out.println("<a href='resumeForm.html'>Back to Form</a>");
            out.println("</body></html>");
            return;
        }

        String name = request.getParameter("name");
        String studentId = request.getParameter("studentId");
        String email = request.getParameter("email");
        String programCode = request.getParameter("programCode");
        String careerObjective = request.getParameter("careerObjective");
        String cgpaStr = request.getParameter("cgpa");
        String expStr = request.getParameter("yearsOfExperience");
        String[] selectedSkills = request.getParameterValues("skills");
        String availableStr = request.getParameter("available");
        String token = request.getParameter("securityToken_515");

        // Validate hidden security token (L1 + L2 = 5 + 1 = 6)
        if (token == null || !token.equals("6")) {
            out.println("<!DOCTYPE html><html><body>");
            out.println("<h3>Error: Invalid security token!</h3>");
            out.println("<a href='resumeForm.html'>Go Back</a>");
            out.println("</body></html>");
            return;
        }

        // Validate campus student email domain
        if (email == null || !email.toLowerCase().endsWith("@student.uitm.edu.my")) {
            out.println("<!DOCTYPE html><html><body>");
            out.println("<h3>Error: Email must end with @student.uitm.edu.my!</h3>");
            out.println("<a href='resumeForm.html'>Go Back</a>");
            out.println("</body></html>");
            return;
        }

        // Parse and validate CGPA (0.00 - 4.00) and Years of Experience
        double cgpa;
        double yearsOfExperience;
        try {
            cgpa = Double.parseDouble(cgpaStr);
            yearsOfExperience = Double.parseDouble(expStr);
        } catch (NumberFormatException e) {
            out.println("<!DOCTYPE html><html><body>");
            out.println("<h3>Error: Invalid numeric format for CGPA or Years of Experience!</h3>");
            out.println("<a href='resumeForm.html'>Go Back</a>");
            out.println("</body></html>");
            return;
        }

        if (cgpa < 0.00 || cgpa > 4.00) {
            out.println("<!DOCTYPE html><html><body>");
            out.println("<h3>Error: CGPA must be between 0.00 and 4.00!</h3>");
            out.println("<a href='resumeForm.html'>Go Back</a>");
            out.println("</body></html>");
            return;
        }

        String technicalSkill = "None";
        int numOfTechnicalSkill = 0;

        if (selectedSkills != null && selectedSkills.length > 0) {
            technicalSkill = String.join(", ", selectedSkills);
            numOfTechnicalSkill = selectedSkills.length;
        }

        boolean available = Boolean.parseBoolean(availableStr);

        ResumeBean resumeBean = new ResumeBean(
                name,
                studentId,
                email,
                programCode,
                careerObjective,
                cgpa,
                yearsOfExperience,
                technicalSkill,
                numOfTechnicalSkill,
                available
        );

        String sessionKey = "candidate_" + studentId + "_profile";
        session.setAttribute(sessionKey, resumeBean);

        editCount++;
        session.setAttribute("editCount", editCount);

        double strengthScore = resumeBean.calculateStrength_0515();

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Resume Confirmation</title>");
        out.println("<link rel='stylesheet' href='preview.css'>");
        out.println("</head><body>");
        out.println("<div class='preview-card'>");
        out.println("<h2>Resume Saved Successfully!</h2>");
        out.println("<p><strong>Session Key:</strong> " + sessionKey + "</p>");
        out.println("<p><strong>Edits Used:</strong> " + editCount + " / " + maxEdits + "</p>");
        out.println("<hr>");
        out.println("<p><strong>Name:</strong> " + resumeBean.getName() + "</p>");
        out.println("<p><strong>Student ID:</strong> " + resumeBean.getStudentId() + "</p>");
        out.println("<p><strong>Email:</strong> " + resumeBean.getEmail() + "</p>");
        out.println("<p><strong>Program Code:</strong> " + resumeBean.getProgramCode() + "</p>");
        out.println("<p><strong>Career Objective:</strong> " + resumeBean.getCareerObjective() + "</p>");
        out.println("<p><strong>CGPA:</strong> " + String.format("%.2f", resumeBean.getCgpa()) + "</p>");
        out.println("<p><strong>Years of Experience:</strong> " + resumeBean.getYearsOfExperience() + "</p>");
        out.println("<p><strong>Technical Skills:</strong> " + resumeBean.getTechnicalSkill()
                + " (" + resumeBean.getNumOfTechnicalSkill() + ")</p>");
        out.println("<p><strong>Available for Internship:</strong> "
                + (resumeBean.isAvailable() ? "Yes" : "No") + "</p>");
        out.println("<hr>");
        out.println("<h3>Calculated Profile Strength Score: "
                + String.format("%.1f", strengthScore) + "%</h3>");
        out.println("<a href='resumeForm.html'>Edit Profile</a>");
        out.println("</div>");
        out.println("</body></html>");
    }
}