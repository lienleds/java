package com.javalearning.oop;

/**
 * 👨‍🎓 Student Class - Demonstrates Inheritance
 * 
 * This class extends Person and shows:
 * - Inheritance (extends keyword)
 * - Constructor chaining (super())
 * - Method overriding
 * - Adding new functionality
 * - Protected access modifier usage
 */
public class Student extends Person {
    // Additional fields specific to Student
    private String studentId;
    private String major;
    private double gpa;
    private int creditsCompleted;
    private String academicLevel;
    
    // Static counter for generating student IDs
    private static int nextStudentNumber = 1001;
    
    // Constants
    public static final double MIN_GPA = 0.0;
    public static final double MAX_GPA = 4.0;
    public static final int CREDITS_FOR_SOPHOMORE = 30;
    public static final int CREDITS_FOR_JUNIOR = 60;
    public static final int CREDITS_FOR_SENIOR = 90;
    
    // Default constructor
    public Student() {
        super(); // Call parent constructor
        this.studentId = generateStudentId();
        this.major = "Undeclared";
        this.gpa = 0.0;
        this.creditsCompleted = 0;
        updateAcademicLevel();
    }
    
    // Constructor with name and age (inherits from Person)
    public Student(String name, int age) {
        super(name, age); // Call parent constructor
        this.studentId = generateStudentId();
        this.major = "Undeclared";
        this.gpa = 0.0;
        this.creditsCompleted = 0;
        updateAcademicLevel();
    }
    
    // Full constructor
    public Student(String name, int age, String email, String major) {
        super(name, age, email, "Campus Housing"); // Call parent constructor
        this.studentId = generateStudentId();
        setMajor(major);
        this.gpa = 0.0;
        this.creditsCompleted = 0;
        updateAcademicLevel();
    }
    
    // Constructor with all fields
    public Student(String name, int age, String email, String major, 
                   double gpa, int creditsCompleted) {
        super(name, age, email, "Campus Housing");
        this.studentId = generateStudentId();
        setMajor(major);
        setGpa(gpa);
        setCreditsCompleted(creditsCompleted);
        updateAcademicLevel();
    }
    
    // Getters
    public String getStudentId() {
        return studentId;
    }
    
    public String getMajor() {
        return major;
    }
    
    public double getGpa() {
        return gpa;
    }
    
    public int getCreditsCompleted() {
        return creditsCompleted;
    }
    
    public String getAcademicLevel() {
        return academicLevel;
    }
    
    // Setters with validation
    public void setMajor(String major) {
        if (major == null || major.trim().isEmpty()) {
            throw new IllegalArgumentException("Major cannot be null or empty");
        }
        this.major = major.trim();
    }
    
    public void setGpa(double gpa) {
        if (gpa < MIN_GPA || gpa > MAX_GPA) {
            throw new IllegalArgumentException(
                String.format("GPA must be between %.1f and %.1f", MIN_GPA, MAX_GPA));
        }
        this.gpa = gpa;
    }
    
    public void setCreditsCompleted(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits completed cannot be negative");
        }
        this.creditsCompleted = credits;
        updateAcademicLevel();
    }
    
    // Business methods specific to Student
    public void enrollInCourse(String courseName, int credits) {
        System.out.printf("Student %s (%s) enrolled in %s (%d credits)%n", 
                         getName(), studentId, courseName, credits);
        this.creditsCompleted += credits;
        updateAcademicLevel();
    }
    
    public void updateGpa(double newGpa) {
        double oldGpa = this.gpa;
        setGpa(newGpa);
        System.out.printf("Student %s GPA updated: %.2f → %.2f%n", 
                         getName(), oldGpa, newGpa);
    }
    
    public boolean isEligibleForGraduation() {
        return creditsCompleted >= 120 && gpa >= 2.0;
    }
    
    public boolean isOnAcademicProbation() {
        return gpa < 2.0;
    }
    
    public boolean isOnDeansList() {
        return gpa >= 3.5 && creditsCompleted >= 12;
    }
    
    public int getCreditsNeededForGraduation() {
        int needed = 120 - creditsCompleted;
        return Math.max(0, needed);
    }
    
    // Override parent method (method overriding)
    @Override
    public void introduce() {
        System.out.printf("Hi, I'm %s, a %d-year-old %s majoring in %s. " +
                         "My student ID is %s and my GPA is %.2f%n", 
                         getName(), getAge(), academicLevel, major, studentId, gpa);
    }
    
    // Overload the introduce method
    public void introduce(boolean includeAcademicInfo) {
        if (includeAcademicInfo) {
            introduce(); // Call the overridden version
            System.out.printf("Credits completed: %d, Credits needed for graduation: %d%n", 
                             creditsCompleted, getCreditsNeededForGraduation());
            
            if (isOnDeansList()) {
                System.out.println("🏆 On Dean's List!");
            } else if (isOnAcademicProbation()) {
                System.out.println("⚠️ On Academic Probation");
            }
        } else {
            super.introduce(); // Call parent's version
        }
    }
    
    // Override celebration method
    @Override
    public void celebrateBirthday() {
        super.celebrateBirthday(); // Call parent method
        System.out.println("Time for a college party! 🎊");
    }
    
    // Additional method for students
    public void graduate() {
        if (isEligibleForGraduation()) {
            System.out.printf("🎓 Congratulations! %s (%s) has graduated with a %s degree in %s!%n", 
                             getName(), studentId, academicLevel, major);
            System.out.printf("Final GPA: %.2f, Total Credits: %d%n", gpa, creditsCompleted);
        } else {
            System.out.printf("❌ %s is not eligible for graduation yet.%n", getName());
            if (gpa < 2.0) {
                System.out.printf("   Minimum GPA required: 2.0 (current: %.2f)%n", gpa);
            }
            if (creditsCompleted < 120) {
                System.out.printf("   Credits needed: %d%n", getCreditsNeededForGraduation());
            }
        }
    }
    
    // Private helper methods
    private static String generateStudentId() {
        return "STU" + (nextStudentNumber++);
    }
    
    private void updateAcademicLevel() {
        if (creditsCompleted < CREDITS_FOR_SOPHOMORE) {
            academicLevel = "Freshman";
        } else if (creditsCompleted < CREDITS_FOR_JUNIOR) {
            academicLevel = "Sophomore";
        } else if (creditsCompleted < CREDITS_FOR_SENIOR) {
            academicLevel = "Junior";
        } else {
            academicLevel = "Senior";
        }
    }
    
    // Override toString method
    @Override
    public String toString() {
        return String.format("Student{%s, studentId='%s', major='%s', gpa=%.2f, " +
                           "creditsCompleted=%d, academicLevel='%s'}", 
                           super.toString().replace("Person{", "").replace("}", ""),
                           studentId, major, gpa, creditsCompleted, academicLevel);
    }
    
    // Override equals method
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false;
        
        Student student = (Student) obj;
        return studentId.equals(student.studentId);
    }
    
    // Override hashCode method
    @Override
    public int hashCode() {
        return super.hashCode() + studentId.hashCode();
    }
    
    // Static factory methods
    public static Student createFreshman(String name, int age, String major) {
        if (age < 16 || age > 25) {
            throw new IllegalArgumentException("Typical freshman age is between 16-25");
        }
        return new Student(name, age, name.toLowerCase().replace(" ", ".") + "@university.edu", major);
    }
    
    public static Student createTransferStudent(String name, int age, String major, 
                                               double gpa, int transferCredits) {
        Student student = new Student(name, age, 
                                    name.toLowerCase().replace(" ", ".") + "@university.edu", major);
        student.setGpa(gpa);
        student.setCreditsCompleted(transferCredits);
        System.out.printf("Transfer student %s admitted with %d credits and %.2f GPA%n", 
                         name, transferCredits, gpa);
        return student;
    }
}