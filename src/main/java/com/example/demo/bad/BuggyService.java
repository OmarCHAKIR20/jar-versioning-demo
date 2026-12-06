package com.example.demo.bad;

/**
 * DELIBERATELY BAD CODE: used to make the SonarQube Quality Gate fail.
 * Every method here contains a real bug that SonarQube reports.
 */
public class BuggyService {

    // Security hotspot: hardcoded credential
    private static final String DB_PASSWORD = "SuperSecret123!";

    public String getDbPassword() {
        return DB_PASSWORD;
    }

    // Bug: "name" is always null inside this if, so name.length() throws NullPointerException
    public int nameLength(String name) {
        if (name == null) {
            return name.length();
        }
        return name.length();
    }

    // Bug: Strings compared with == instead of equals()
    public boolean isAdmin(String role) {
        return role == "admin";
    }

    // Bug: division by zero
    public int average(int total) {
        int count = 0;
        return total / count;
    }

    // Bug: the result of trim() is ignored, so the method does nothing useful
    public String clean(String input) {
        input.trim();
        return input;
    }
}
