package com.eightfold.transformer.parser;

import com.eightfold.transformer.model.Candidate;
import com.eightfold.transformer.model.Education;
import com.eightfold.transformer.model.Experience;
import com.eightfold.transformer.model.Skill;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TextParser {

    public Candidate parse(String filePath) throws IOException {
        Candidate candidate = new Candidate();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                readLine(candidate, line);
            }
        }

        return candidate;
    }

    private void readLine(Candidate candidate, String line) {
        String trimmedLine = line.trim();
        String lowerLine = trimmedLine.toLowerCase();

        if (lowerLine.startsWith("skills")) {
            readSkills(candidate, trimmedLine);
        } else if (lowerLine.startsWith("education")) {
            readEducation(candidate, trimmedLine);
        } else if (lowerLine.startsWith("experience")) {
            readExperience(candidate, trimmedLine);
        }
    }

    private void readSkills(Candidate candidate, String line) {
        String value = valueAfterColon(line);
        String[] skillNames = value.split(",");

        for (String skillName : skillNames) {
            String cleanedSkill = skillName.trim();

            if (!cleanedSkill.isEmpty()) {
                candidate.getSkills().add(new Skill(cleanedSkill));
            }
        }
    }

    private void readEducation(Candidate candidate, String line) {
        String value = valueAfterColon(line);
        String[] parts = value.split(",");

        Education education = new Education();

        if (parts.length > 0) {
            education.setInstitution(parts[0].trim());
        }
        if (parts.length > 1) {
            education.setDegree(parts[1].trim());
        }
        if (parts.length > 2) {
            education.setGraduationYear(toYear(parts[2].trim()));
        }

        candidate.setEducation(education);
    }

    private void readExperience(Candidate candidate, String line) {
        String value = valueAfterColon(line);
        String[] parts = value.split(",");

        Experience experience = new Experience();

        if (parts.length > 0) {
            experience.setCompany(parts[0].trim());
        }
        if (parts.length > 1) {
            experience.setTitle(parts[1].trim());
        }
        if (parts.length > 2) {
            experience.setStartDate(parts[2].trim());
        }
        if (parts.length > 3) {
            experience.setEndDate(parts[3].trim());
        }
        if (parts.length > 4) {
            experience.setDescription(parts[4].trim());
        }

        candidate.setExperience(experience);
    }

    private String valueAfterColon(String line) {
        int colonIndex = line.indexOf(":");

        if (colonIndex == -1) {
            return "";
        }

        return line.substring(colonIndex + 1).trim();
    }

    private int toYear(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException exception) {
            return 0;
        }
    }
}
