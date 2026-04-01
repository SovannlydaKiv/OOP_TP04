import java.util.*;

class student {
    String name;
    int age;
    int id;

    public student(String name, int age, int id) {
        this.name = name;
        this.age = age;
        this.id = id;
    }
}
public class ex01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<student> stu = new ArrayList<>();
        int count = 1;
        String choice = "y";

        while (choice.equalsIgnoreCase("y")) {
            System.out.println("Student #" + count + ":");
            System.out.print("Id: "); int id = input.nextInt();
            System.out.print("Name: "); String name = input.next();
            System.out.print("Age: "); int age = input.nextInt();
            stu.add(new student(name, age, id));
            System.out.print("Do you want to add more (y/n)?: ");
            choice = input.next();
            count++;
        }

        System.out.println("=================================================");
        System.out.printf("| %-4s | %-12s | %-16s | %-4s |\n", "No", "ID", "Name", "Age");
        System.out.println("=================================================");
        
        for (int i = 0; i < stu.size(); i++) {
            student s = stu.get(i);
            System.out.printf("| %-4d | %-12d | %-16s | %-4d |\n", i+1, s.id, s.name, s.age);
        }
        System.out.println("=================================================");
        
        input.close();
    }
    
}
