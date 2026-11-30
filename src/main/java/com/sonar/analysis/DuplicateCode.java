package com.sonar.analysis;

/**
 * Demonstrates intentional code duplication across multiple methods
 * for static code analysis using SonarQube.
 *
 * <p>SonarQube's Java Copy-Paste Detector (CPD) flags duplicated blocks when
 * at least 10 successive statements (and sufficient tokens) are identical
 * across methods or files. Both {@link #processRetailOrder(String, double, int)}
 * and {@link #processWholesaleOrder(String, double, int)} as well as
 * {@link #processExpressOrder(String, double, int)} intentionally share an
 * identical multi-statement calculation and reporting block.</p>
 */
public class DuplicateCode {

    /**
     * Processes a standard retail order and prints an itemized invoice summary.
     *
     * @param customerName name of the customer placing the order
     * @param unitPrice    price per unit in USD
     * @param quantity     number of units ordered
     */
    public void processRetailOrder(String customerName, double unitPrice, int quantity) {
        System.out.println("=== Retail Order Processing ===");

        // INTENTIONAL DUPLICATE CODE START (16 consecutive identical statements)
        // SonarQube should detect this block as duplicated across methods.
        double subtotal = unitPrice * quantity;
        double discountRate = 0.0;
        if (subtotal >= 500.0) {
            discountRate = 0.15;
        } else if (subtotal >= 200.0) {
            discountRate = 0.08;
        } else {
            discountRate = 0.02;
        }
        double discountAmount = subtotal * discountRate;
        double discountedTotal = subtotal - discountAmount;
        double taxAmount = discountedTotal * 0.18;
        double shippingFee = discountedTotal >= 300.0 ? 0.0 : 25.0;
        double finalTotal = discountedTotal + taxAmount + shippingFee;
        int loyaltyPoints = (int) (finalTotal / 10);

        System.out.println("Customer Name   : " + customerName);
        System.out.println("Quantity        : " + quantity);
        System.out.println("Unit Price      : $" + String.format("%.2f", unitPrice));
        System.out.println("Subtotal        : $" + String.format("%.2f", subtotal));
        System.out.println("Discount Applied: $" + String.format("%.2f", discountAmount));
        System.out.println("Tax (18%)       : $" + String.format("%.2f", taxAmount));
        System.out.println("Shipping Fee    : $" + String.format("%.2f", shippingFee));
        System.out.println("Final Total     : $" + String.format("%.2f", finalTotal));
        System.out.println("Loyalty Points  : " + loyaltyPoints);
        System.out.println("----------------------------------------");
        // INTENTIONAL DUPLICATE CODE END
    }

    /**
     * Processes a wholesale order and prints an itemized invoice summary.
     *
     * <p>Note: The billing, tax, shipping, and printing logic below is intentionally
     * duplicated from {@link #processRetailOrder(String, double, int)} so that
     * SonarQube identifies duplicated blocks and maintainability issues.</p>
     *
     * @param customerName name of the business or wholesale buyer
     * @param unitPrice    price per unit in USD
     * @param quantity     number of units ordered
     */
    public void processWholesaleOrder(String customerName, double unitPrice, int quantity) {
        System.out.println("=== Wholesale Order Processing ===");

        // INTENTIONAL DUPLICATE CODE START (identical consecutive statements)
        // Duplicated intentionally from processRetailOrder() for SonarQube demonstration.
        double subtotal = unitPrice * quantity;
        double discountRate = 0.0;
        if (subtotal >= 500.0) {
            discountRate = 0.15;
        } else if (subtotal >= 200.0) {
            discountRate = 0.08;
        } else {
            discountRate = 0.02;
        }
        double discountAmount = subtotal * discountRate;
        double discountedTotal = subtotal - discountAmount;
        double taxAmount = discountedTotal * 0.18;
        double shippingFee = discountedTotal >= 300.0 ? 0.0 : 25.0;
        double finalTotal = discountedTotal + taxAmount + shippingFee;
        int loyaltyPoints = (int) (finalTotal / 10);

        System.out.println("Customer Name   : " + customerName);
        System.out.println("Quantity        : " + quantity);
        System.out.println("Unit Price      : $" + String.format("%.2f", unitPrice));
        System.out.println("Subtotal        : $" + String.format("%.2f", subtotal));
        System.out.println("Discount Applied: $" + String.format("%.2f", discountAmount));
        System.out.println("Tax (18%)       : $" + String.format("%.2f", taxAmount));
        System.out.println("Shipping Fee    : $" + String.format("%.2f", shippingFee));
        System.out.println("Final Total     : $" + String.format("%.2f", finalTotal));
        System.out.println("Loyalty Points  : " + loyaltyPoints);
        System.out.println("----------------------------------------");
        // INTENTIONAL DUPLICATE CODE END
    }

    /**
     * Processes an express order and prints an itemized invoice summary.
     *
     * <p>Note: This method also intentionally duplicates the exact same billing
     * and console reporting block to amplify the duplication percentage metric
     * reported by SonarQube.</p>
     *
     * @param customerName name of the express customer
     * @param unitPrice    price per unit in USD
     * @param quantity     number of units ordered
     */
    public void processExpressOrder(String customerName, double unitPrice, int quantity) {
        System.out.println("=== Express Order Processing ===");

        // INTENTIONAL DUPLICATE CODE START (identical consecutive statements)
        // Duplicated intentionally from processRetailOrder() for SonarQube demonstration.
        double subtotal = unitPrice * quantity;
        double discountRate = 0.0;
        if (subtotal >= 500.0) {
            discountRate = 0.15;
        } else if (subtotal >= 200.0) {
            discountRate = 0.08;
        } else {
            discountRate = 0.02;
        }
        double discountAmount = subtotal * discountRate;
        double discountedTotal = subtotal - discountAmount;
        double taxAmount = discountedTotal * 0.18;
        double shippingFee = discountedTotal >= 300.0 ? 0.0 : 25.0;
        double finalTotal = discountedTotal + taxAmount + shippingFee;
        int loyaltyPoints = (int) (finalTotal / 10);

        System.out.println("Customer Name   : " + customerName);
        System.out.println("Quantity        : " + quantity);
        System.out.println("Unit Price      : $" + String.format("%.2f", unitPrice));
        System.out.println("Subtotal        : $" + String.format("%.2f", subtotal));
        System.out.println("Discount Applied: $" + String.format("%.2f", discountAmount));
        System.out.println("Tax (18%)       : $" + String.format("%.2f", taxAmount));
        System.out.println("Shipping Fee    : $" + String.format("%.2f", shippingFee));
        System.out.println("Final Total     : $" + String.format("%.2f", finalTotal));
        System.out.println("Loyalty Points  : " + loyaltyPoints);
        System.out.println("----------------------------------------");
        // INTENTIONAL DUPLICATE CODE END
    }
}
