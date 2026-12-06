package com.example.demo.bad;

import java.util.ArrayList;
import java.util.List;

/**
 * DELIBERATELY DUPLICATED CODE: OrderCalculator and InvoiceCalculator are copies
 * of each other, so SonarQube reports duplicated lines. No tests cover them either.
 */
public class InvoiceCalculator {

    public double computeTotal(List<Double> prices, double taxRate, double discount, String country) {
        double subtotal = 0;
        for (Double price : prices) {
            if (price != null && price > 0) {
                subtotal = subtotal + price;
            }
        }
        double tax = subtotal * taxRate;
        double shipping;
        if ("FR".equals(country)) {
            shipping = 5.0;
        } else if ("MA".equals(country)) {
            shipping = 8.0;
        } else if ("US".equals(country)) {
            shipping = 15.0;
        } else {
            shipping = 25.0;
        }
        if (subtotal > 100) {
            shipping = 0;
        }
        double total = subtotal + tax + shipping;
        if (discount > 0 && discount < 1) {
            total = total - (total * discount);
        } else if (discount >= 1) {
            total = total - discount;
        }
        if (total < 0) {
            total = 0;
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public List<String> summarize(List<Double> prices, String country) {
        List<String> lines = new ArrayList<>();
        int index = 1;
        for (Double price : prices) {
            if (price == null) {
                lines.add(index + ": missing price");
            } else if (price <= 0) {
                lines.add(index + ": invalid price " + price);
            } else {
                lines.add(index + ": " + price + " (" + country + ")");
            }
            index++;
        }
        lines.add("count=" + prices.size());
        lines.add("country=" + country);
        return lines;
    }
}
