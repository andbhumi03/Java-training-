import java.util.Scanner;

    public class StudentManagement {
        static Scanner sc = new Scanner(System.in);
        static String[] names = new String[20];
        static String[] courses = new String[20];
        static int count = 0;
        public static void displayMenu() {
            System.out.println("1. Add Student");
            System.out.println("2. List Students");
            System.out.println("3. Search by Name");
            System.out.println("4. Count Students");
            System.out.println("5. Exit");
            System.out.println("6. Update Course");
            System.out.println("7. Delete Student");
            System.out.print("Enter choice: ");
        }

        // Add student
        public static void addStudent() {

            if (count == 20) {
                System.out.println("Student list is full!");
                return;
            }
            System.out.print("Enter student name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be blank!");
                return;
            }
            // Check duplicate names
            for (int i = 0; i < count; i++) {
                if (names[i].equalsIgnoreCase(name)) {
                    System.out.println("Duplicate student name!");
                    return;
                }
            }
            System.out.print("Enter course name: ");
            String course = sc.nextLine().trim();
            if (course.isEmpty()) {
                System.out.println("Course name cannot be blank!");
                return;
            }
            names[count] = name;
            courses[count] = course;
            count++;
            System.out.println("Student added successfully!");
        }
        // List students
        public static void listStudents() {
            if (count == 0) {
                System.out.println("Student list is empty!");
                return;
            }
            for (int i = 0; i < count; i++) {
                System.out.println(
                        (i + 1) + ". " + names[i] + " - " + courses[i]
                );
            }
        }
        // Search student
        public static void searchStudent() {
            if (count == 0) {
                System.out.println("Student list is empty!");
                return;
            }
            System.out.print("Enter student name to search: ");
            String search = sc.nextLine().trim();
            boolean found = false;
            for (int i = 0; i < count; i++) {
                if (names[i].equalsIgnoreCase(search)) {
                    System.out.println("Student found!");
                    System.out.println("Name: " + names[i]);
                    System.out.println("Course: " + courses[i]);

                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("No student found!");
            }
        }
        // Count students
        public static void countStudents() {
            System.out.println("Total students: " + count);
        }
        // Update course
        public static void updateCourse() {
            System.out.print("Enter student name: ");
            String search = sc.nextLine().trim();
            for (int i = 0; i < count; i++) {
                if (names[i].equalsIgnoreCase(search)) {
                    System.out.print("Enter new course: ");
                    String newCourse = sc.nextLine().trim();
                    if (newCourse.isEmpty()) {
                        System.out.println("Course cannot be blank!");
                        return;
                    }
                    courses[i] = newCourse;
                    System.out.println("Course updated successfully!");
                    return;
                }
            }
            System.out.println("Student not found!");
        }
        // Delete student
        public static void deleteStudent() {
            System.out.print("Enter student name to delete: ");
            String search = sc.nextLine().trim();
            for (int i = 0; i < count; i++) {
                if (names[i].equalsIgnoreCase(search)) {
                    // Shift array values to the left
                    for (int j = i; j < count - 1; j++) {
                        names[j] = names[j + 1];
                        courses[j] = courses[j + 1];
                    }
                    names[count - 1] = null;
                    courses[count - 1] = null;
                    count--;
                    System.out.println("Student deleted successfully!");
                    return;
                }
            }
            System.out.println("Student not found!");
        }
        // Main method
        public static void main(String[] args) {
            int choice;
            do {
                displayMenu();
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        listStudents();
                        break;
                    case 3:
                        searchStudent();
                        break;
                    case 4:
                        countStudents();
                        break;
                    case 5:
                        System.out.println("Exiting program...");
                        break;
                    case 6:
                        updateCourse();
                        break;
                    case 7:
                        deleteStudent();
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } while (choice != 5);
            sc.close();
        }
    }


