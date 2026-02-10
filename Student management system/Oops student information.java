import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no of person: ");
        int n = sc.nextInt();
        sc.nextLine();

        personDetails[] per = new personDetails[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter the details of person " + (i + 1));

            System.out.print("Enter Name of the student: ");
            String name = sc.nextLine();

            System.out.print("Enter Father's Name: ");
            String bookname = sc.nextLine();

            System.out.print("Enter Mother's  Name: ");
            String authorname = sc.nextLine();

            System.out.print("Enter Age: ");
            int dueDate = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Department: ");
            String returnedDate = sc.nextInLine();
            sc.nextLine();

            per[i] = new personDetails(name, fathername, mothername, age, department);
        }
        System.out.println("------Details-----");
        for (personDetails p : per) {
            p.display();
        }
    }
}

class personDetails {
    String name;
    String fathername;
    String motherName;
    int age;
    String department;

    personDetails(String name, String fathername, String mothername, int age, String department) {
        this.name = name;
        this.fathername = fathername;
        this.mothername = mothername;
        this.age = age;
        this.department = department;
    }

    void display() {
        System.out.println("Person Name: " + name);
        System.out.println("Father's Name : " + fathername);
        System.out.println("Mother's Name: " + mothername);
        System.out.println("Age: " + age);
        System.out.println("Department: "+department);
        }
    }
}
