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

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Book Name: ");
            String bookname = sc.nextLine();

            System.out.print("Enter Author Name: ");
            String authorname = sc.nextLine();

            System.out.print("Enter Due Date (as number): ");
            int dueDate = sc.nextInt();

            System.out.print("Enter Returned Date (as number): ");
            int returnedDate = sc.nextInt();
            sc.nextLine();

            per[i] = new personDetails(name, bookname, authorname, dueDate, returnedDate);
        }
        System.out.println("------Details-----");
        for (personDetails p : per) {
            p.display();
        }
    }
}

class personDetails {
    String name;
    String bookname;
    String authorName;
    int dueDate;
    int returnedDate;

    personDetails(String name, String bookname, String authorName, int dueDate, int returnedDate) {
        this.name = name;
        this.bookname = bookname;
        this.authorName = authorName;
        this.dueDate = dueDate;
        this.returnedDate = returnedDate;
    }

    void display() {
        System.out.println("Person Name: " + name);
        System.out.println("Book Name : " + bookname);
        System.out.println("Author Name: " + authorName);
        System.out.println("Due Date: " + dueDate);

        if (returnedDate > dueDate) {
            System.out.println("Status: Not Returned");
        } else {
            System.out.println("Status: Returned");
        }
    }
}
