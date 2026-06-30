package com.eightfold.transformer.cli;

import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

import com.eightfold.transformer.model.Candidate;
import com.eightfold.transformer.parser.CsvParser;
import com.eightfold.transformer.parser.TextParser;
import com.eightfold.transformer.service.ConfidenceService;
import com.eightfold.transformer.service.MergeService;
import com.eightfold.transformer.service.NormalizationService;
import com.eightfold.transformer.service.OutputService;
import com.eightfold.transformer.service.ProvenanceService;

public class CommandLineInterface {

    private final CsvParser csvParser;
    private final TextParser textParser;
    private final MergeService mergeService;
    private final NormalizationService normalizationService;
    private final ConfidenceService confidenceService;
    private final ProvenanceService provenanceService;
    private final OutputService outputService;

    public CommandLineInterface() {
        this.csvParser = new CsvParser();
        this.textParser = new TextParser();
        this.mergeService = new MergeService();
        this.normalizationService = new NormalizationService();
        this.confidenceService = new ConfidenceService();
        this.provenanceService = new ProvenanceService();
        this.outputService = new OutputService();
    }

    public void start() throws Exception {
        try (Scanner scanner = new Scanner(System.in)) {
            printHeader();

            int candidateNumber = askCandidate(scanner);
            String candidateFolder = "candidate" + candidateNumber;

            Candidate csvCandidate = csvParser.parse(Path.of("input", candidateFolder, "recruiter.csv").toString());
            System.out.println("\n===== CSV DATA =====");
System.out.println(csvCandidate);
            System.out.println("\n===== CSV Candidate =====");
System.out.println("ID: " + csvCandidate.getCandidateId());
System.out.println("Name: " + csvCandidate.getFullName());
System.out.println("Email: " + csvCandidate.getEmail());
System.out.println("Phone: " + csvCandidate.getPhone());
System.out.println("Location: " + csvCandidate.getLocation());
System.out.println("Company: " + csvCandidate.getCurrentCompany());
System.out.println("Job Title: " + csvCandidate.getJobTitle());
            Candidate textCandidate = textParser.parse(Path.of("input", candidateFolder, "resume.txt").toString());
System.out.println("\n===== TXT DATA =====");
System.out.println(textCandidate);
            Candidate candidate = mergeService.merge(csvCandidate, textCandidate);
            System.out.println("\n===== MERGED DATA =====");
System.out.println(candidate);
            System.out.println("\n===== After Merge =====");
System.out.println("Name: " + candidate.getFullName());
System.out.println("Email: " + candidate.getEmail());
System.out.println("Phone: " + candidate.getPhone());
            candidate = normalizationService.normalize(candidate);
            System.out.println("\n===== After Normalization =====");
System.out.println("Name: " + candidate.getFullName());
System.out.println("Email: " + candidate.getEmail());
System.out.println("Phone: " + candidate.getPhone());
            candidate.setConfidence(confidenceService.calculateConfidence(csvCandidate, textCandidate));
            provenanceService.addProvenance(candidate, csvCandidate, textCandidate);

            Set<String> selectedFields = askSelectedFields(scanner);
            boolean includeConfidence = askIncludeConfidence(scanner);
            boolean omitMissingValues = askMissingValuePreference(scanner);

            Path outputFolder = Path.of("output");
            Path defaultOutputPath = outputFolder.resolve(candidateFolder + "_default.json");
            Path customOutputPath = outputFolder.resolve(candidateFolder + "_custom.json");

            outputService.writeDefault(candidate, defaultOutputPath, includeConfidence, omitMissingValues);
            outputService.writeCustom(candidate, customOutputPath, selectedFields, includeConfidence, omitMissingValues);

            System.out.println("Generated " + defaultOutputPath);
            System.out.println("Generated " + customOutputPath);
        }
    }

    private void printHeader() {
        System.out.println("====================================");
        System.out.println("Candidate Data Transformer");
        System.out.println("====================================");
    }

    private int askCandidate(Scanner scanner) {
        while (true) {
            System.out.println("Select Candidate");
            System.out.println("1 Candidate 1");
            System.out.println("2 Candidate 2");
            System.out.println("3 Candidate 3");

            String input = scanner.nextLine().trim();
            if (input.equals("1") || input.equals("2") || input.equals("3")) {
                return Integer.parseInt(input);
            }

            System.out.println("Please enter 1, 2, or 3.");
        }
    }

    private Set<String> askSelectedFields(Scanner scanner) {
        while (true) {
            System.out.println("Select required fields");
            System.out.println("1 Name");
            System.out.println("2 Email");
            System.out.println("3 Phone");
            System.out.println("4 Skills");
            System.out.println("5 Education");
            System.out.println("6 Experience");
            System.out.println("Example");
            System.out.println("1,2,4");

            Set<String> selectedFields = parseSelectedFields(scanner.nextLine());
            if (!selectedFields.isEmpty()) {
                return selectedFields;
            }

            System.out.println("Please select at least one field.");
        }
    }

    private Set<String> parseSelectedFields(String input) {
        Set<String> fields = new LinkedHashSet<>();
        String[] choices = input.split(",");

        for (String choice : choices) {
            switch (choice.trim()) {
                case "1" -> fields.add("fullName");
                case "2" -> fields.add("email");
                case "3" -> fields.add("phone");
                case "4" -> fields.add("skills");
                case "5" -> fields.add("education");
                case "6" -> fields.add("experience");
                default -> {
                }
            }
        }

        return fields;
    }

    private boolean askIncludeConfidence(Scanner scanner) {
        while (true) {
            System.out.println("Include Confidence?");
            System.out.println("Y/N");

            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("Y")) {
                return true;
            }
            if (input.equalsIgnoreCase("N")) {
                return false;
            }

            System.out.println("Please enter Y or N.");
        }
    }

    private boolean askMissingValuePreference(Scanner scanner) {
        while (true) {
            System.out.println("Missing Values");
            System.out.println("1 Null");
            System.out.println("2 Omit");

            String input = scanner.nextLine().trim();
            if (input.equals("1")) {
                return false;
            }
            if (input.equals("2")) {
                return true;
            }

            System.out.println("Please enter 1 or 2.");
        }
    }
}
