package HCLTraining.miniProject3;
    import java.util.*;

// ---------------- CUSTOM EXCEPTIONS ----------------
class DuplicateEnoException extends Exception {
    public DuplicateEnoException(String msg) {
        super(msg);
    }
}

class InvalidPercentageException extends Exception {
    public InvalidPercentageException(String msg) {
        super(msg);
    }
}

class EmptyFieldException extends Exception {
    public EmptyFieldException(String msg) {
        super(msg);
    }
}

// ---------------- STUDENT CLASS ----------------
class Student {
    int eno;
    String name;
    String branch;
    int sem;
    double percentage;

    Student(int eno, String name, String branch, int sem, double percentage) {
        this.eno = eno;
        this.name = name;
        this.branch = branch;
        this.sem = sem;
        this.percentage = percentage;
    }
}

// ---------------- MAIN CLASS ----------------
public class MiniProject3 {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // ---------------- LOGIN SYSTEM ----------------
    static void login() {
        String username = "admin";
        String password = "admin123";

        System.out.print("Enter Username: ");
        String u = sc.next();
        System.out.print("Enter Password: ");
        String p = sc.next();

        if (u.equals(username) && p.equals(password)) {
            System.out.println("Login Successful\n");
        } else {
            System.out.println("Invalid Login Credentials");
            System.exit(0);
        }
    }

    // ---------------- ADD STUDENT ----------------
    static void addStudent() {
        try {
            System.out.print("Enter Eno: ");
            int eno = sc.nextInt();

            for (Student s : students) {
                if (s.eno == eno)
                    throw new DuplicateEnoException("Eno must be unique!");
            }

            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Branch: ");
            String branch = sc.nextLine();
            if (branch.isEmpty())
                throw new EmptyFieldException("Branch cannot be empty");

            System.out.print("Enter Semester: ");
            int sem = sc.nextInt();

            System.out.print("Enter Percentage: ");
            double percentage = sc.nextDouble();
            if (percentage <= 0)
                throw new InvalidPercentageException("Percentage must be positive");

            students.add(new Student(eno, name, branch, sem, percentage));
            System.out.println("Student Added Successfully");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------------- DISPLAY ALL ----------------
    static void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No Records Found");
            return;
        }

        for (Student s : students) {
            System.out.println(s.eno + " " + s.name + " " + s.branch +
                               " Sem:" + s.sem + " %:" + s.percentage);
        }
    }

    // ---------------- SEARCH BY ENO ----------------
    static void searchByEno() {
        System.out.print("Enter Eno: ");
        int eno = sc.nextInt();

        for (Student s : students) {
            if (s.eno == eno) {
                System.out.println("Student Found: " + s.name + " " + s.branch);
                return;
            }
        }
        System.out.println("Student Not Found");
    }

    // ---------------- UPDATE BRANCH ----------------
    static void updateBranch() {
        System.out.print("Enter Eno: ");
        int eno = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.eno == eno) {
                System.out.print("Enter New Branch: ");
                String branch = sc.nextLine();
                if (branch.isEmpty()) {
                    System.out.println("Branch cannot be empty");
                    return;
                }
                s.branch = branch;
                System.out.println("Branch Updated Successfully");
                return;
            }
        }
        System.out.println("Student Not Found");
    }

    // ---------------- DELETE BY ENO ----------------
    static void deleteByEno() {
        System.out.print("Enter Eno: ");
        int eno = sc.nextInt();

        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            if (it.next().eno == eno) {
                it.remove();
                System.out.println("Student Deleted");
                return;
            }
        }
        System.out.println("Student Not Found");
    }

    // ---------------- SORT STUDENTS ----------------
    static void displaySorted() {
        students.sort(Comparator.comparingDouble(s -> s.percentage));
        displayAll();
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {
        login();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by Eno");
            System.out.println("4. Update Student Branch");
            System.out.println("5. Delete Student by Eno");
            System.out.println("6. Display Sorted Students");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: displayAll(); break;
                case 3: searchByEno(); break;
                case 4: updateBranch(); break;
                case 5: deleteByEno(); break;
                case 6: displaySorted(); break;
                case 7:
                    System.out.println("Thank You!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}


