package jdbc;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Records Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Simulate Multi-threading");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Name: "); String name = sc.next();
                        System.out.print("Age: "); int age = sc.nextInt();
                        System.out.print("Grade: "); String grade = sc.next();
                        dao.addStudent(name, age, grade);
                    }
                    case 2 -> dao.viewStudents();
                    case 3 -> {
                        System.out.print("ID: "); int id = sc.nextInt();
                        System.out.print("New Name: "); String name = sc.next();
                        System.out.print("New Age: "); int age = sc.nextInt();
                        System.out.print("New Grade: "); String grade = sc.next();
                        dao.updateStudent(id, name, age, grade);
                    }
                    case 4 -> {
                        System.out.print("ID to delete: "); int id = sc.nextInt();
                        dao.deleteStudent(id);
                    }
                    case 5 -> {
                        // simulate multiple users
                        Thread t1 = new StudentThread(dao, "add");
                        Thread t2 = new StudentThread(dao, "view");
                        t1.start();
                        t2.start();

                        t1.join();
                        t2.join();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } while (choice != 0);
    }
}

