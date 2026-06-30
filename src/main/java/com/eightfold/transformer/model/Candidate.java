package com.eightfold.transformer.model;

import java.util.ArrayList;
import java.util.List;

public class Candidate {

    private String candidateId;
    private String fullName;
    private String email;
    private String phone;
    private String location;
    private String currentCompany;
    private String jobTitle;
    private List<Skill> skills;
    private Education education;
    private Experience experience;
    private double confidence;
    private List<Provenance> provenance;

    // Creates an empty candidate with ready-to-use lists.
    public Candidate() {
        this.skills = new ArrayList<>();
        this.provenance = new ArrayList<>();
    }

    public Candidate(String candidateId, String fullName, String email, String phone, String location,
                     String currentCompany, String jobTitle, List<Skill> skills, Education education,
                     Experience experience, double confidence, List<Provenance> provenance) {
        this.candidateId = candidateId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.location = location;
        this.currentCompany = currentCompany;
        this.jobTitle = jobTitle;
        this.skills = skills != null ? skills : new ArrayList<>();
        this.education = education;
        this.experience = experience;
        this.confidence = confidence;
        this.provenance = provenance != null ? provenance : new ArrayList<>();
    }

    public String getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(String candidateId) {
        this.candidateId = candidateId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCurrentCompany() {
        return currentCompany;
    }

    public void setCurrentCompany(String currentCompany) {
        this.currentCompany = currentCompany;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public void setSkills(List<Skill> skills) {
        this.skills = skills != null ? skills : new ArrayList<>();
    }

    public Education getEducation() {
        return education;
    }

    public void setEducation(Education education) {
        this.education = education;
    }

    public Experience getExperience() {
        return experience;
    }

    public void setExperience(Experience experience) {
        this.experience = experience;
    }

    public double getConfidence() {
        return confidence;
    }

    public void setConfidence(double confidence) {
        this.confidence = confidence;
    }

    public List<Provenance> getProvenance() {
        return provenance;
    }

    public void setProvenance(List<Provenance> provenance) {
        this.provenance = provenance != null ? provenance : new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Candidate{"
                + "candidateId='" + candidateId + '\''
                + ", fullName='" + fullName + '\''
                + ", email='" + email + '\''
                + ", phone='" + phone + '\''
                + ", location='" + location + '\''
                + ", currentCompany='" + currentCompany + '\''
                + ", jobTitle='" + jobTitle + '\''
                + ", skills=" + skills
                + ", education=" + education
                + ", experience=" + experience
                + ", confidence=" + confidence
                + ", provenance=" + provenance
                + '}';
    }
}
