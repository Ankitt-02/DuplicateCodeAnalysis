package com.sonar.analysis;

/**
 * Entry point to demonstrate execution of the {@link DuplicateCode} class
 * for the SonarQube static code analysis lab experiment.
 */
public class Main {

    /**
     * Runs sample retail, wholesale, and express order workflows.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        DuplicateCode processor = new DuplicateCode();

        System.out.println("Starting Duplicate Code Analysis Demo...\n");

        processor.processRetailOrder("Alice Johnson", 45.00, 5);
        processor.processWholesaleOrder("Apex Distributors", 32.50, 20);
        processor.processExpressOrder("Rahul Sharma", 60.00, 3);

        System.out.println("Order processing demonstration completed.");
    }
}
