package com.eightfold.transformer.service;

import com.eightfold.transformer.model.Candidate;
import com.eightfold.transformer.model.Skill;

import java.util.ArrayList;
import java.util.List;

public class MergeService {

    public Candidate merge(Candidate csvCandidate, Candidate textCandidate) {
        if (csvCandidate == null) {
            csvCandidate = new Candidate();
        }
        if (textCandidate == null) {
            textCandidate = new Candidate();
        }

        Candidate mergedCandidate = new Candidate();

        mergedCandidate.setCandidateId(firstValue(csvCandidate.getCandidateId(), textCandidate.getCandidateId()));
        mergedCandidate.setFullName(firstValue(csvCandidate.getFullName(), textCandidate.getFullName()));
        mergedCandidate.setEmail(firstValue(csvCandidate.getEmail(), textCandidate.getEmail()));
        mergedCandidate.setPhone(firstValue(csvCandidate.getPhone(), textCandidate.getPhone()));
        mergedCandidate.setLocation(firstValue(csvCandidate.getLocation(), textCandidate.getLocation()));
        mergedCandidate.setCurrentCompany(firstValue(csvCandidate.getCurrentCompany(), textCandidate.getCurrentCompany()));
        mergedCandidate.setJobTitle(firstValue(csvCandidate.getJobTitle(), textCandidate.getJobTitle()));
        mergedCandidate.setSkills(mergeSkills(csvCandidate.getSkills(), textCandidate.getSkills()));
        mergedCandidate.setEducation(csvCandidate.getEducation() != null
                ? csvCandidate.getEducation()
                : textCandidate.getEducation());
        mergedCandidate.setExperience(csvCandidate.getExperience() != null
                ? csvCandidate.getExperience()
                : textCandidate.getExperience());

        return mergedCandidate;
    }

    private String firstValue(String csvValue, String textValue) {
        if (hasValue(csvValue)) {
            return csvValue;
        }
        return textValue;
    }

    private List<Skill> mergeSkills(List<Skill> csvSkills, List<Skill> textSkills) {
        List<Skill> mergedSkills = new ArrayList<>();

        addSkills(mergedSkills, csvSkills);
        addSkills(mergedSkills, textSkills);

        return mergedSkills;
    }

    private void addSkills(List<Skill> mergedSkills, List<Skill> sourceSkills) {
        if (sourceSkills == null) {
            return;
        }

        for (Skill skill : sourceSkills) {
            if (skill != null && hasValue(skill.getName()) && !containsSkill(mergedSkills, skill.getName())) {
                mergedSkills.add(skill);
            }
        }
    }

    private boolean containsSkill(List<Skill> skills, String skillName) {
        for (Skill skill : skills) {
            if (skill.getName().equalsIgnoreCase(skillName.trim())) {
                return true;
            }
        }
        return false;
    }

    private boolean hasValue(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
