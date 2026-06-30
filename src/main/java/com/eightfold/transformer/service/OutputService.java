package com.eightfold.transformer.service;

import com.eightfold.transformer.model.Candidate;
import com.eightfold.transformer.model.Education;
import com.eightfold.transformer.model.Experience;
import com.eightfold.transformer.model.Skill;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class OutputService {

    private final ObjectMapper objectMapper;

    public OutputService() {
        this.objectMapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
    }

    public void writeDefault(Candidate candidate, Path outputPath, boolean includeConfidence,
                             boolean omitMissingValues) throws IOException {
        Map<String, Object> output = new LinkedHashMap<>();

        put(output, "candidateId", candidate.getCandidateId(), omitMissingValues);
        put(output, "name", candidate.getFullName(), omitMissingValues);
        put(output, "email", candidate.getEmail(), omitMissingValues);
        put(output, "phone", candidate.getPhone(), omitMissingValues);
        put(output, "location", candidate.getLocation(), omitMissingValues);
        put(output, "currentCompany", candidate.getCurrentCompany(), omitMissingValues);
        put(output, "jobTitle", candidate.getJobTitle(), omitMissingValues);
        put(output, "skills", candidate.getSkills(), omitMissingValues);
        put(output, "education", candidate.getEducation(), omitMissingValues);
        put(output, "experience", candidate.getExperience(), omitMissingValues);
        if (includeConfidence) {
            output.put("confidence", candidate.getConfidence());
        }
        put(output, "provenance", candidate.getProvenance(), omitMissingValues);

        write(output, outputPath);
    }

    public void writeCustom(Candidate candidate, Path outputPath, Set<String> selectedFields,
                            boolean includeConfidence, boolean omitMissingValues) throws IOException {
        Map<String, Object> output = new LinkedHashMap<>();

        if (selectedFields.contains("fullName")) {
            put(output, "name", candidate.getFullName(), omitMissingValues);
        }
        if (selectedFields.contains("email")) {
            put(output, "email", candidate.getEmail(), omitMissingValues);
        }
        if (selectedFields.contains("phone")) {
            put(output, "phone", candidate.getPhone(), omitMissingValues);
        }
        if (selectedFields.contains("skills")) {
            put(output, "skills", candidate.getSkills(), omitMissingValues);
        }
        if (selectedFields.contains("education")) {
            put(output, "education", candidate.getEducation(), omitMissingValues);
        }
        if (selectedFields.contains("experience")) {
            put(output, "experience", candidate.getExperience(), omitMissingValues);
        }
        if (includeConfidence) {
            output.put("confidence", candidate.getConfidence());
        }
        put(output, "provenance", candidate.getProvenance(), omitMissingValues);

        write(output, outputPath);
    }

    private void put(Map<String, Object> output, String fieldName, Object value, boolean omitMissingValues) {
        Object jsonValue = toJsonValue(value);

        if (omitMissingValues && jsonValue == null) {
            return;
        }

        output.put(fieldName, jsonValue);
    }

    private Object toJsonValue(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof String text && text.trim().isEmpty()) {
            return null;
        }
        if (value instanceof List<?> list && list.isEmpty()) {
            return null;
        }
        if (value instanceof Education education && isMissing(education)) {
            return null;
        }
        if (value instanceof Experience experience && isMissing(experience)) {
            return null;
        }
        if (value instanceof Skill skill && isBlank(skill.getName())) {
            return null;
        }

        return value;
    }

    private boolean isMissing(Education education) {
        return isBlank(education.getInstitution())
                && isBlank(education.getDegree())
                && education.getGraduationYear() == 0;
    }

    private boolean isMissing(Experience experience) {
        return isBlank(experience.getCompany())
                && isBlank(experience.getTitle())
                && isBlank(experience.getStartDate())
                && isBlank(experience.getEndDate())
                && isBlank(experience.getDescription());
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private void write(Map<String, Object> output, Path outputPath) throws IOException {
        Files.createDirectories(outputPath.getParent());
        objectMapper.writeValue(outputPath.toFile(), output);
    }
}
