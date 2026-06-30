package com.eightfold.transformer.parser;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import com.eightfold.transformer.model.Candidate;

public class CsvParser {

    public Candidate parse(String filePath) throws IOException {

        Candidate candidate = new Candidate();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            // Read header and data row
            String headerLine = reader.readLine();
            String valueLine = reader.readLine();

            if (headerLine == null || valueLine == null) {
                return candidate;
            }

            String[] headers = headerLine.split(",");
            String[] values = valueLine.split(",");

            for (int i = 0; i < headers.length && i < values.length; i++) {

                String column = headers[i].trim().toLowerCase();
                String value = values[i].trim();

                switch (column) {

                    case "candidateid":
                    case "candidate_id":
                        candidate.setCandidateId(value);
                        break;

                    case "fullname":
                    case "full_name":
                        candidate.setFullName(value);
                        break;

                    case "email":
                        candidate.setEmail(value);
                        break;

                    case "phone":
                        candidate.setPhone(value);
                        break;

                    case "location":
                        candidate.setLocation(value);
                        break;

                    case "currentcompany":
                    case "current_company":
                        candidate.setCurrentCompany(value);
                        break;

                    case "jobtitle":
                    case "job_title":
                        candidate.setJobTitle(value);
                        break;
                }
            }

        }

        return candidate;
    }
}