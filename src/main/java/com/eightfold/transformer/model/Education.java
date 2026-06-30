package com.eightfold.transformer.model;

public class Education {

    private String institution;
    private String degree;
    private int graduationYear;

    // Default constructor keeps the model simple for later parsing code.
    public Education() {
    }

    public Education(String institution, String degree, int graduationYear) {
        this.institution = institution;
        this.degree = degree;
        this.graduationYear = graduationYear;
    }

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public int getGraduationYear() {
        return graduationYear;
    }

    public void setGraduationYear(int graduationYear) {
        this.graduationYear = graduationYear;
    }

    @Override
    public String toString() {
        return "Education{"
                + "institution='" + institution + '\''
                + ", degree='" + degree + '\''
                + ", graduationYear=" + graduationYear
                + '}';
    }
}
