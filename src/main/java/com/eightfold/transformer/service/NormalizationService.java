package com.eightfold.transformer.service;

import com.eightfold.transformer.model.Candidate;
import com.eightfold.transformer.model.Skill;

import java.util.ArrayList;
import java.util.List;

public class NormalizationService {

    public Candidate normalize(Candidate candidate) {
        if (candidate == null) {
            return new Candidate();
        }

        candidate.setCandidateId(clean(candidate.getCandidateId()));
        candidate.setFullName(clean(candidate.getFullName()));
        candidate.setEmail(normalizeEmail(candidate.getEmail()));
        candidate.setPhone(normalizePhone(candidate.getPhone()));
        candidate.setLocation(clean(candidate.getLocation()));
        candidate.setCurrentCompany(clean(candidate.getCurrentCompany()));
        candidate.setJobTitle(clean(candidate.getJobTitle()));
        candidate.setSkills(normalizeSkills(candidate.getSkills()));

        return candidate;
    }

    private String normalizeEmail(String email) {
        return clean(email).toLowerCase();
    }

    private String normalizePhone(String phone) {
        String cleanedPhone = clean(phone);

        if (cleanedPhone.length() == 10 && !cleanedPhone.startsWith("+91")) {
            return "+91" + cleanedPhone;
        }

        return cleanedPhone;
    }

    private List<Skill> normalizeSkills(List<Skill> skills) {
        List<Skill> normalizedSkills = new ArrayList<>();

        if (skills == null) {
            return normalizedSkills;
        }

        for (Skill skill : skills) {
            if (skill != null && !clean(skill.getName()).isEmpty()) {
                normalizedSkills.add(new Skill(toTitleCase(skill.getName())));
            }
        }

        return normalizedSkills;
    }

    private String toTitleCase(String text) {
        String cleanedText = clean(text).toLowerCase();

        if (cleanedText.isEmpty()) {
            return "";
        }

        return cleanedText.substring(0, 1).toUpperCase() + cleanedText.substring(1);
    }

    private String clean(String text) {
        if (text == null) {
            return "";
        }
        return text.trim();
    }
}
