import java.util.List;
import java.util.Scanner;

public class StudentPortal {

    static Scanner input = new Scanner(System.in);
    static StudentRepository repository = new StudentRepository();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n======================================");
            System.out.println("      STUDENT MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Show Percentage & Grade");
            System.out.println("7. Exit");
            System.out.println("======================================");

            System.out.print("Enter Choice : ");

            try {
                choice = input.nextInt();

                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        viewStudents();
                        break;
                    case 3:
                        searchStudent();
                        break;
                    case 4:
                        updateStudent();
                        break;
                    case 5:
                        deleteStudent();
                        break;
                    case 6:
                        showResult();
                        break;
                    case 7:
                        System.out.println("\nThank you for using the system.");
                        break;
                    default:
                        System.out.println("Invalid Choice.");
                }
            } catch (Exception e) {
                System.out.println("Please enter a valid number.");
                input.nextLine();
                choice = 0;
            }
        } while (choice != 7);
    }

    // ========================================
    static void addStudent() {
        try {
            System.out.print("Student ID : ");
            int id = input.nextInt();
            input.nextLine();

            System.out.print("Student Name : ");
            String name = input.nextLine();

            System.out.print("Course : ");
            String course = input.nextLine();

            System.out.print("Semester : ");
            int semester = input.nextInt();

            System.out.print("Marks 1 : ");
            int m1 = input.nextInt();

            System.out.print("Marks 2 : ");
            int m2 = input.nextInt();

            System.out.print("Marks 3 : ");
            int m3 = input.nextInt();

            Student student = new Student(
                    id,
                    name,
                    course,
                    semester,
                    m1,
                    m2,
                    m3
            );

            if (repository.addStudent(student))
                System.out.println("Student Added Successfully.");
            else
                System.out.println("Insertion Failed.");
        } catch (Exception e) {
            System.out.println("Invalid Input.");
            input.nextLine();
        }
    }

    // ========================================
    static void viewStudents() {
        List<Student> students = repository.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No Records Found.");
            return;
        }

        for (Student s : students)
            s.displayStudent();
    }

    // ========================================
    static void searchStudent() {
        System.out.print("Enter Student ID : ");
        int id = input.nextInt();

        Student student = repository.searchStudent(id);

        if (student == null)
            System.out.println("Student Not Found.");
        else
            student.displayStudent();
    }

    // ========================================
    static void updateStudent() {
        System.out.print("Student ID : ");
        int id = input.nextInt();
        input.nextLine();

        Student existing = repository.searchStudent(id);

        if (existing == null) {
            System.out.println("Student Not Found.");
            return;
        }

        System.out.print("New Name : ");
        String name = input.nextLine();

        System.out.print("Course : ");
        String course = input.nextLine();

        System.out.print("Semester : ");
        int semester = input.nextInt();

        System.out.print("Marks 1 : ");
        int m1 = input.nextInt();

        System.out.print("Marks 2 : ");
        int m2 = input.nextInt();

        System.out.print("Marks 3 : ");
        int m3 = input.nextInt();

        Student student = new Student(
                id,
                name,
                course,
                semester,
                m1,
                m2,
                m3
        );

        if (repository.updateStudent(student))
            System.out.println("Record Updated Successfully.");
        else
            System.out.println("Update Failed.");
    }

    // ========================================
    static void deleteStudent() {
        System.out.print("Student ID : ");
        int id = input.nextInt();

        if (repository.deleteStudent(id))
            System.out.println("Student Deleted.");
        else
            System.out.println("Student Not Found.");
    }

    // ========================================
    static void showResult() {
        System.out.print("Enter Student ID : ");
        int id = input.nextInt();

        repository.showResult(id);
    }
}
