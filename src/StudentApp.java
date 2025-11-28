import java.util.*;

public class StudentApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAOImpl();

        while (true) {
            System.out.println("\n---- Student Management ----");
            System.out.println("1. Add Student");
            System.out.println("2. Get Student by ID");
            System.out.println("3. Get All Students");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    System.out.print("Course: ");
                    String course = sc.next();
                    dao.addStudent(new Student(name, age, course));
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.println(dao.getStudent(id));
                    break;

                case 3:
                    dao.getAllStudents().forEach(System.out::println);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int uid = sc.nextInt();
                    System.out.print("Name: ");
                    String uname = sc.next();
                    System.out.print("Age: ");
                    int uage = sc.nextInt();
                    System.out.print("Course: ");
                    String ucourse = sc.next();
                    dao.updateStudent(new Student(uid, uname, uage, ucourse));
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    int did = sc.nextInt();
                    dao.deleteStudent(did);
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}
