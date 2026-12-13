
package com.example.student_results;

// MODULE 1: JAVA BASICS AND PROGRAM STRUCTURE
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.Vector;

// This controller is required by Spring Boot to connect our
// Java application to the web. Our Module 1 calculations below
// are deliberately organised in a procedural, step-by-step way.

@Controller
public class HomeController {

    // ========================================================
    // JAVA SYNTAX AND RESERVED WORDS
    // ========================================================
    //
    // public, class, static, void, int, double, if, else,
    // for, while, do, return and final are examples of Java
    // reserved words or keywords.
    //
    // Keywords have predefined meanings in Java and cannot
    // be used as ordinary variable names.
    //
    // Java is case-sensitive: totalStudents and totalstudents
    // are different identifiers.
    //
    // Statements generally end with a semicolon.
    // Curly braces {} define blocks of code.

    @GetMapping("/")
    public String home(Model model) {

       
        // 1. DATA TYPES, VARIABLE DECLARATION AND ASSIGNMENT
        // A variable is a named memory location used to store
        // information that may be used or changed in a program.
        //
        // Declaration specifies the variable's data type and name.
        // Initialisation assigns its first value.
        //
        // Common Java data types:
        // int     - whole numbers
        // double  - decimal numbers
        // float   - decimal numbers with lower precision
        // char    - a single character
        // boolean - true or false
        // String  - a sequence of characters (reference type)

        String schoolName = "EduResults Demonstration School";

        int totalStudents = 120;
        int totalSubjects = 6;
        int studentsPassed = 98;

        double totalMarks = 3425.0;
        int numberOfMarks = 50;

        boolean resultsPublished = true;

        char schoolSection = 'A';

        // Demonstrating assignment and updating a variable.
        int additionalStudents = 5;
        totalStudents = totalStudents + additionalStudents;

        // Compound assignment operator.
        additionalStudents += 2;

        // Increment operator.
        additionalStudents++;

        // ====================================================
        // 2. CONSTANTS
        // ====================================================
        //
        // A constant is a value that should not change after
        // it has been assigned.
        //
        // The final keyword prevents reassignment.
        //
        // Constants are useful for fixed academic rules.

        final int PASS_MARK = 50;
        final int MAXIMUM_MARK = 100;
        final int NUMBER_OF_SUBJECTS = 6;

      
        // 3. OPERATORS AND EXPRESSIONS
        // Arithmetic operators:
        // + addition
        // - subtraction
        // * multiplication
        // / division
        // % modulus (remainder)
        //
        // Relational operators:
        // == equal to
        // != not equal to
        // > greater than
        // < less than
        // >= greater than or equal to
        // <= less than or equal to
        //
        // Logical operators:
        // && logical AND
        // || logical OR
        // !  logical NOT
        //
        // Assignment operators:
        // =, +=, -=, *=, /=
        //
        // Increment and decrement:
        // ++ and --

        double classAverage = totalMarks / numberOfMarks;

        double passRate =
                ((double) studentsPassed / totalStudents) * 100;

        double remainingMarks = totalMarks % numberOfMarks;

        // Relational and logical expressions.
        boolean classHasPassed = classAverage >= PASS_MARK;

        boolean validAverage =
                classAverage >= 0 && classAverage <= MAXIMUM_MARK;

        boolean resultsCanBePublished =
                resultsPublished && totalStudents > 0;

        
        // 4. CONTROL STRUCTURES: SELECTION
        // Selection allows a program to make decisions.
        //
        // if, if-else and if-else-if are used when decisions
        // depend on conditions.
        //
        // We use these structures to assign academic grades.

        String classGrade;

        if (classAverage >= 80) {
            classGrade = "A";
        } else if (classAverage >= 70) {
            classGrade = "B";
        } else if (classAverage >= 60) {
            classGrade = "C";
        } else if (classAverage >= PASS_MARK) {
            classGrade = "D";
        } else {
            classGrade = "F";
        }

        
        // 5. CONTROL STRUCTURES: SWITCH
       // switch selects one action from several alternatives.
        // It is useful for menus, categories and fixed choices.

        int performanceBand = 2;
        String performanceRemark;

        switch (performanceBand) {
            case 1:
                performanceRemark = "Excellent performance";
                break;

            case 2:
                performanceRemark = "Good performance";
                break;

            case 3:
                performanceRemark = "Average performance";
                break;

            case 4:
                performanceRemark = "Needs improvement";
                break;

            default:
                performanceRemark = "Performance not classified";
        }

        
        // 6. STRING MANIPULATION
        // String stores text such as student names, admission
        // numbers and school names.
        //
        // Common String operations:
        // +                 concatenation
        // length()          number of characters
        // trim()            removes surrounding spaces
        // equals()          compares String contents
        // equalsIgnoreCase() compares without considering case
        // contains()        checks whether text is present
        // substring()       extracts part of a String

        String sampleStudentName = "  Amina Nakato  ";

        // Remove unnecessary spaces.
        String cleanStudentName = sampleStudentName.trim();

        // Find the number of characters.
        int nameLength = cleanStudentName.length();

        // Compare String values.
        boolean correctStudentName =
                cleanStudentName.equals("Amina Nakato");

        boolean sameStudentName =
                cleanStudentName.equalsIgnoreCase("AMINA NAKATO");

        // Check whether a name contains a particular word.
        boolean containsNakato =
                cleanStudentName.contains("Nakato");

        // Extract part of an admission number.
        String admissionNumber = "STU2026001";

        String admissionPrefix =
                admissionNumber.substring(0, 3);

        // String concatenation.
        String studentDescription =
                cleanStudentName + " - " + admissionNumber;

        
        // 7. INPUT AND OUTPUT MANIPULATION
        // Java provides System.out.print(), println() and
        // printf() for displaying output.
        //
        // System.out.println() displays information in the
        // application terminal.
        //
        // In our web application, HTML forms will collect
        // information from users, while Spring Model sends
        // Java results to the frontend.
        //
        // Scanner is a standard Java class for reading
        // keyboard input in console applications. We will
        // use browser forms for user input in this web project.

        System.out.println("SCHOOL STUDENT RESULTS MANAGEMENT SYSTEM");
        System.out.println("School: " + schoolName);
        System.out.println("Total Students: " + totalStudents);

        System.out.printf(
                "Class Average: %.2f%n", classAverage
        );

        System.out.printf(
                "Pass Rate: %.2f%%%n", passRate
        );

        System.out.println("Class Grade: " + classGrade);

        // 8. ARRAYS: CONSTRUCTION AND INITIALISATION
        // An array stores multiple values of the same data type.
        //
        // Arrays have a fixed length once created.
        //
        // Array indexes begin at zero.
        //
        // We use arrays to store subject names and marks.

        String[] subjectNames = {
                "Mathematics",
                "English",
                "Biology",
                "Chemistry",
                "Physics",
                "Computer Studies"
        };

        double[] subjectAverages = {
                75.0, 64.0, 66.0, 69.0, 72.0, 65.0
        };

        // Accessing an individual array element.
        String firstSubject = subjectNames[0];

        double firstSubjectAverage = subjectAverages[0];

        // Updating an array element.
        subjectAverages[0] = 78.0;

        // The length property returns the number of elements.
        int subjectCount = subjectNames.length;

       
        // 9. CONTROL STRUCTURES: FOR LOOP
       // A for loop repeats instructions a known number
        // of times.
        //
        // Here, we use it to process all subject averages.

        double calculatedSubjectTotal = 0;

        String subjectSummary = "";

        for (int i = 0; i < subjectNames.length; i++) {

            calculatedSubjectTotal += subjectAverages[i];

            subjectSummary += subjectNames[i]
                    + ": "
                    + subjectAverages[i]
                    + "%; ";

            System.out.println(
                    subjectNames[i] + ": " + subjectAverages[i]
            );
        }

        double calculatedClassAverage =
                calculatedSubjectTotal / subjectAverages.length;

        
        // 10. CONTROL STRUCTURES: WHILE LOOP
        // A while loop repeats as long as a condition is true.
        //
        // We use it to count how many subject averages meet
        // the pass mark.

        int index = 0;
        int subjectsPassed = 0;

        while (index < subjectAverages.length) {

            if (subjectAverages[index] >= PASS_MARK) {
                subjectsPassed++;
            }

            index++;
        }

       
        // 11. CONTROL STRUCTURES: DO-WHILE LOOP
        // A do-while loop executes its instructions at least
        // once before checking the condition.
        //
        // Here, we demonstrate its use in displaying subject
        // names. This loop is useful when an action must happen
        // at least once.

        int subjectIndex = 0;
        String subjectList = "";

        if (subjectNames.length > 0) {

            do {
                subjectList += subjectNames[subjectIndex] + ", ";
                subjectIndex++;

            } while (subjectIndex < subjectNames.length);
        }

        // 12. PASSING ARRAYS AND VARIABLES
        // Arrays and variables can be passed as arguments
        // to methods for processing.
        //
        // The method below receives an array parameter and
        // calculates its average.
        //
        // This is an introductory demonstration of passing
        // information. Methods are developed further in Module 3.

        double calculatedAverage =
                calculateArrayAverage(subjectAverages);

        
        // 13. VECTOR CLASS AND ITS METHODS
        // Vector is a resizable collection in Java.
        //
        // Unlike a normal array, its size can change when
        // elements are added or removed.
        //
        // Common Vector methods:
        // add()       adds an element
        // get()       retrieves an element
        // set()       updates an element
        // remove()    removes an element
        // size()      returns the number of elements
        // contains()  checks whether an element exists
        // isEmpty()   checks whether the Vector is empty

        Vector<String> studentNames = new Vector<>();

        // Adding students.
        studentNames.add("Amina Nakato");
        studentNames.add("Peter Okello");
        studentNames.add("Grace Namusoke");

        // Retrieving a student.
        String firstStudent = studentNames.get(0);

        // Updating a student name.
        studentNames.set(1, "Peter Ochieng");

        // Checking whether a student exists.
        boolean studentExists =
                studentNames.contains("Grace Namusoke");

        // Removing a student.
        studentNames.remove("Amina Nakato");

        // Getting the current collection size.
        int registeredStudents = studentNames.size();

        // Checking whether the collection is empty.
        boolean noStudentsRegistered = studentNames.isEmpty();

        // Iterating through the Vector using a for loop.
        String recentStudentDisplay = "";

        for (String student : studentNames) {
            recentStudentDisplay += student + "; ";
        }

        
        // 14. FORMATTING OUTPUT FOR THE FRONTEND
        // We use String.format() to control how calculated
        // numerical values are displayed.
        //
        // %.1f means display one decimal place.
        // %% displays the percentage symbol.

        String averageDisplay =
                String.format("%.1f%%", classAverage);

        String passRateDisplay =
                String.format("%.1f%%", passRate);

       
        // 15. PASSING JAVA DATA TO THE HTML FRONTEND
       // Model.addAttribute() transfers information from
        // Java to our Thymeleaf HTML page.
        //
        // This connects our Java programming concepts to
        // the visible School Results Management dashboard.

        model.addAttribute("schoolName", schoolName);

        model.addAttribute("totalStudents", totalStudents);
        model.addAttribute("totalSubjects", totalSubjects);

        model.addAttribute("averageDisplay", averageDisplay);
        model.addAttribute("passRateDisplay", passRateDisplay);

        model.addAttribute("passMark", PASS_MARK);
        model.addAttribute("classGrade", classGrade);
        model.addAttribute("performanceRemark", performanceRemark);

        model.addAttribute("resultsPublished", resultsPublished);
        model.addAttribute("classHasPassed", classHasPassed);
        model.addAttribute("validAverage", validAverage);

        model.addAttribute("cleanStudentName", cleanStudentName);
        model.addAttribute("nameLength", nameLength);
        model.addAttribute("admissionPrefix", admissionPrefix);
        model.addAttribute("studentDescription", studentDescription);

        model.addAttribute("firstSubject", firstSubject);
        model.addAttribute("firstSubjectAverage", firstSubjectAverage);
        model.addAttribute("subjectCount", subjectCount);

        model.addAttribute("subjectSummary", subjectSummary);
        model.addAttribute("calculatedClassAverage", calculatedClassAverage);
        model.addAttribute("subjectsPassed", subjectsPassed);
        model.addAttribute("subjectList", subjectList);

        model.addAttribute("calculatedAverage", calculatedAverage);

        model.addAttribute("firstStudent", firstStudent);
        model.addAttribute("studentExists", studentExists);
        model.addAttribute("registeredStudents", registeredStudents);
        model.addAttribute("noStudentsRegistered", noStudentsRegistered);
        model.addAttribute("recentStudentDisplay", recentStudentDisplay);

        // Return the HTML template called index.html.
        return "index";
    }

    
    // 16. INTRODUCTION TO PASSING ARRAYS TO METHODS
    // This method receives an array as a parameter.
    // It processes the array and returns a calculated value.
    //
    // values is the parameter.
    // subjectAverages in the method call is the argument.
    //
    // Detailed method creation, calling, overloading and
    // overriding will be covered in Module 3.

    public static double calculateArrayAverage(double[] values) {

        if (values == null || values.length == 0) {
            return 0;
        }

        double total = 0;

        for (double value : values) {
            total += value;
        }

        return total / values.length;
    }
}
