package com.eightfold.transformer.service;

import com.eightfold.transformer.model.Candidate;

public class ConfidenceService {

    public double calculateConfidence(Candidate csvCandidate, Candidate textCandidate) {
        if (csvCandidate == null) {
            csvCandidate = new Candidate();
        }
        if (textCandidate == null) {
            textCandidate = new Candidate();
        }

        double totalScore = 0.0;
        int fieldCount = 0;

        totalScore += scoreField(csvCandidate.getCandidateId(), textCandidate.getCandidateId());
        fieldCount += countField(csvCandidate.getCandidateId(), textCandidate.getCandidateId());

        totalScore += scoreField(csvCandidate.getFullName(), textCandidate.getFullName());
        fieldCount += countField(csvCandidate.getFullName(), textCandidate.getFullName());

        totalScore += scoreField(csvCandidate.getEmail(), textCandidate.getEmail());
        fieldCount += countField(csvCandidate.getEmail(), textCandidate.getEmail());

        totalScore += scoreField(csvCandidate.getPhone(), textCandidate.getPhone());
        fieldCount += countField(csvCandidate.getPhone(), textCandidate.getPhone());

        totalScore += scoreField(csvCandidate.getLocation(), textCandidate.getLocation());
        fieldCount += countField(csvCandidate.getLocation(), textCandidate.getLocation());

        totalScore += scoreField(csvCandidate.getCurrentCompany(), textCandidate.getCurrentCompany());
        fieldCount += countField(csvCandidate.getCurrentCompany(), textCandidate.getCurrentCompany());

        totalScore += scoreField(csvCandidate.getJobTitle(), textCandidate.getJobTitle());
        fieldCount += countField(csvCandidate.getJobTitle(), textCandidate.getJobTitle());

        if (csvCandidate.getSkills() != null && !csvCandidate.getSkills().isEmpty()
                && textCandidate.getSkills() != null && !textCandidate.getSkills().isEmpty()) {
            totalScore += 0.95;
            fieldCount++;
        } else if (csvCandidate.getSkills() != null && !csvCandidate.getSkills().isEmpty()) {
            totalScore += 0.80;
            fieldCount++;
        } else if (textCandidate.getSkills() != null && !textCandidate.getSkills().isEmpty()) {
            totalScore += 0.75;
            fieldCount++;
        }

        totalScore += scoreObject(csvCandidate.getEducation(), textCandidate.getEducation());
        fieldCount += countObject(csvCandidate.getEducation(), textCandidate.getEducation());

        totalScore += scoreObject(csvCandidate.getExperience(), textCandidate.getExperience());
        fieldCount += countObject(csvCandidate.getExperience(), textCandidate.getExperience());

        if (fieldCount == 0) {
            return 0.0;
        }

        return totalScore / fieldCount;
    }

    private double scoreField(String csvValue, String textValue) {
        if (hasValue(csvValue) && hasValue(textValue)) {
            return 0.95;
        }
        if (hasValue(csvValue)) {
            return 0.80;
        }
        if (hasValue(textValue)) {
            return 0.75;
        }
        return 0.0;
    }

    private int countField(String csvValue, String textValue) {
        if (hasValue(csvValue) || hasValue(textValue)) {
            return 1;
        }
        return 0;
    }

    private double scoreObject(Object csvValue, Object textValue) {
        if (csvValue != null && textValue != null) {
            return 0.95;
        }
        if (csvValue != null) {
            return 0.80;
        }
        if (textValue != null) {
            return 0.75;
        }
        return 0.0;
    }

    private int countObject(Object csvValue, Object textValue) {
        if (csvValue != null || textValue != null) {
            return 1;
        }
        return 0;
    }

    private boolean hasValue(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
