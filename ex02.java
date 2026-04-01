import java.util.*;
class Student {
        int id, age;
        String name;

        Student(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }
    }

public class ex02 {

    static class StudentManager {
        Student[] students = new Student[100];
        int count = 0;
        Scanner sc = new Scanner(System.in);

        public void viewAll() {
            System.out.println("=================================================");
            System.out.printf("| %-4s | %-12s | %-16s | %-4s |\n", "No", "ID", "Name", "Age");
            System.out.println("=================================================");
            for (int i = 0; i < count; i++) {
                Student s = students[i];
                System.out.printf("| %-4d | %-12d | %-16s | %-4d |\n", i+1, s.id, s.name, s.age);
            }
            System.out.println("=================================================");
        }

        public void addStudent() {
            System.out.println("==== Add a new student ====");
            System.out.print("Id: "); 
            int id = sc.nextInt();

            System.out.print("Name: "); 
            String name = sc.next();

            System.out.print("Age: "); 
            int age = sc.nextInt();
            
            students[count++] = new Student(id, name, age);
            System.out.println("Student added.");
        }

        public void deleteStudent() {
            System.out.println("==== Delete a student ====");
            while (true) {
                System.out.print("Input student ID: ");
                int id = sc.nextInt();
                int index = -1;
                for (int i = 0; i < count; i++) {
                    if (students[i].id == id) { index = i; break; }
                }
                if (index == -1) {
                    System.out.println("Student is not found. Try again");
                } else {
                    Student s = students[index];
                    System.out.println("The following student has been deleted.");
                    System.out.printf("| %-4d | %-6d | %-12s | %-4d |\n", index+1, s.id, s.name, s.age);
                    for (int i = index; i < count - 1; i++) students[i] = students[i+1];
                    students[--count] = null;
                    break;
                }
            }
        }

        public void run() {
            students[count++] = new Student(111, "Tola", 17);
            students[count++] = new Student(222, "Makara", 16);
            students[count++] = new Student(333, "Kompheak", 25);

            int choice;
            do {
                System.out.println("\n==== Menu ====");
                System.out.println("1. View all students");
                System.out.println("2. Add a new student");
                System.out.println("3. Delete a student");
                System.out.println("4. Quit");
                System.out.print("Choose an option: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1: viewAll(); break;
                    case 2: addStudent(); break;
                    case 3: deleteStudent(); break;
                }
            } while (choice != 4);
        }
    }

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.run();
    }
}