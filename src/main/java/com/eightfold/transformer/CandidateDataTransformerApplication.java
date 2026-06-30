package com.eightfold.transformer;

import com.eightfold.transformer.cli.CommandLineInterface;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CandidateDataTransformerApplication {

    public static void main(String[] args) throws Exception {
        new CommandLineInterface().start();
    }
}
