public class Student {
    private int studentId;
    private String studentName;
    private String course;
    private int semester;
    private int marks1;
    private int marks2;
    private int marks3;
    private double percentage;
    private String grade;

    // Default Constructor
    public Student() {
    }

    // Parameterized Constructor
    public Student(int studentId, String studentName, String course,
                   int semester, int marks1, int marks2, int marks3) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.course = course;
        this.semester = semester;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
        calculateResult();
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCourse() {
        return course;
    }

    public int getSemester() {
        return semester;
    }

    public int getMarks1() {
        return marks1;
    }

    public int getMarks2() {
        return marks2;
    }

    public int getMarks3() {
        return marks3;
    }

    public double getPercentage() {
        return percentage;
    }

    public String getGrade() {
        return grade;
    }

    // Setters
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public void setMarks1(int marks1) {
        this.marks1 = marks1;
        calculateResult();
    }

    public void setMarks2(int marks2) {
        this.marks2 = marks2;
        calculateResult();
    }

    public void setMarks3(int marks3) {
        this.marks3 = marks3;
        calculateResult();
    }

    // Method Overloading
    public double calculatePercentage() {
        return (marks1 + marks2 + marks3) / 3.0;
    }

    public double calculatePercentage(int totalMarks) {
        return (totalMarks / 300.0) * 100;
    }

    // Percentage & Grade Calculation
    public void calculateResult() {
        percentage = calculatePercentage();
        if (percentage >= 90)
            grade = "A+";
        else if (percentage >= 80)
            grade = "A";
        else if (percentage >= 70)
            grade = "B";
        else if (percentage >= 60)
            grade = "C";
        else if (percentage >= 50)
            grade = "D";
        else
            grade = "F";
    }

    // Display Details
    public void displayStudent() {
        System.out.println("--------------------------------------");
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + studentName);
        System.out.println("Course     : " + course);
        System.out.println("Semester   : " + semester);
        System.out.println("Marks");
        System.out.println("Subject 1 : " + marks1);
        System.out.println("Subject 2 : " + marks2);
        System.out.println("Subject 3 : " + marks3);
        System.out.printf("Percentage : %.2f%%\n", percentage);
        System.out.println("Grade      : " + grade);
        System.out.println("--------------------------------------");
    }
}
