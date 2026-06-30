package com.eightfold.transformer.service;

import com.eightfold.transformer.model.Candidate;
import com.eightfold.transformer.model.Provenance;

import java.util.ArrayList;
import java.util.List;

public class ProvenanceService {

    public void addProvenance(Candidate candidate, Candidate csvCandidate, Candidate textCandidate) {
        if (candidate == null) {
            return;
        }
        if (csvCandidate == null) {
            csvCandidate = new Candidate();
        }
        if (textCandidate == null) {
            textCandidate = new Candidate();
        }

        List<Provenance> provenanceList = new ArrayList<>();

        addTextField(provenanceList, "candidateId", csvCandidate.getCandidateId(), textCandidate.getCandidateId());
        addTextField(provenanceList, "fullName", csvCandidate.getFullName(), textCandidate.getFullName());
        addTextField(provenanceList, "email", csvCandidate.getEmail(), textCandidate.getEmail());
        addTextField(provenanceList, "phone", csvCandidate.getPhone(), textCandidate.getPhone());
        addTextField(provenanceList, "location", csvCandidate.getLocation(), textCandidate.getLocation());
        addTextField(provenanceList, "currentCompany", csvCandidate.getCurrentCompany(), textCandidate.getCurrentCompany());
        addTextField(provenanceList, "jobTitle", csvCandidate.getJobTitle(), textCandidate.getJobTitle());

        addObjectField(provenanceList, "skills", hasSkills(csvCandidate), hasSkills(textCandidate));
        addObjectField(provenanceList, "education", csvCandidate.getEducation() != null, textCandidate.getEducation() != null);
        addObjectField(provenanceList, "experience", csvCandidate.getExperience() != null, textCandidate.getExperience() != null);

        candidate.setProvenance(provenanceList);
    }

    private void addTextField(List<Provenance> provenanceList, String fieldName, String csvValue, String textValue) {
        if (hasValue(csvValue) && hasValue(textValue)) {
            provenanceList.add(new Provenance(fieldName, "CSV and TXT"));
        } else if (hasValue(csvValue)) {
            provenanceList.add(new Provenance(fieldName, "CSV"));
        } else if (hasValue(textValue)) {
            provenanceList.add(new Provenance(fieldName, "TXT"));
        }
    }

    private void addObjectField(List<Provenance> provenanceList, String fieldName, boolean hasCsvValue,
                                boolean hasTextValue) {
        if (hasCsvValue && hasTextValue) {
            provenanceList.add(new Provenance(fieldName, "CSV and TXT"));
        } else if (hasCsvValue) {
            provenanceList.add(new Provenance(fieldName, "CSV"));
        } else if (hasTextValue) {
            provenanceList.add(new Provenance(fieldName, "TXT"));
        }
    }

    private boolean hasSkills(Candidate candidate) {
        return candidate.getSkills() != null && !candidate.getSkills().isEmpty();
    }

    private boolean hasValue(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
