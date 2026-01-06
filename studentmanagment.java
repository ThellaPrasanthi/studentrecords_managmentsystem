import java.util.Scanner;

class Student {
    int studentId;
    String studentName;
    int studentAge;
    String studentDepartment;
    Student next;

    Student(int id, String name, int age, String dept) {
        this.studentId = id;
        this.studentName = name;
        this.studentAge = age;
        this.studentDepartment = dept;
        this.next = null;
    }
}

class RecordsManagement {
    Student head = null;

    void addStudent(int id, String name, int age, String dept) {
        Student newRecord = new Student(id, name, age, dept);
        newRecord.next = head;
        head = newRecord;
        System.out.println(id + " has been added successfully");
    }

    void display() {
        if (head == null) {
            System.out.println("NO RECORDS ARE FOUND");
            return;
        }
        Student temp = head;
        System.out.println("STUDENT RECORDS:");
        while (temp != null) {
            System.out.println("ID: " + temp.studentId +
                    ", NAME: " + temp.studentName +
                    ", AGE: " + temp.studentAge +
                    ", DEPARTMENT: " + temp.studentDepartment);
            temp = temp.next;
        }
    }

    void deleteRecord(int refId) {
        if (head == null) {
            System.out.println("NO RECORDS ARE FOUND");
            return;
        }
        if (head.studentId == refId) {
            head = head.next;
            System.out.println(refId + " has been deleted successfully");
            return;
        }
        Student temp = head;
        while (temp.next != null && temp.next.studentId != refId) {
            temp = temp.next;
        }
        if (temp.next == null) {
            System.out.println("Record with ID " + refId + " not found");
            return;
        }
        temp.next = temp.next.next;
        System.out.println(refId + " has been deleted successfully");
    }

    Student searchRecord(int refId) {
        Student temp = head;
        while (temp != null) {
            if (temp.studentId == refId) return temp;
            temp = temp.next;
        }
        return null;
    }

    void updateRecord(int id, String name, Integer age, String dept) {
        Student temp = head;
        while (temp != null) {
            if (temp.studentId == id) {
                if (name != null) temp.studentName = name;
                if (age != null) temp.studentAge = age;
                if (dept != null) temp.studentDepartment = dept;
                System.out.println(id + " is successfully updated");
                return;
            }
            temp = temp.next;
        }
        System.out.println("Student not found. Add the record first.");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RecordsManagement rm = new RecordsManagement();

        System.out.println("WELCOME TO STUDENT RECORDS MANAGEMENT SYSTEM");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add Record");
            System.out.println("2. Update Record");
            System.out.println("3. Search Record");
            System.out.println("4. Delete Record");
            System.out.println("5. Display All Records");
            System.out.println("6. Quit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter student age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter department: ");
                    String dept = sc.nextLine();
                    rm.addStudent(id, name, age, dept);
                    break;

                case 2:
                    System.out.print("Enter student ID: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("1. Update Name");
                    System.out.println("2. Update Age");
                    System.out.println("3. Update Department");
                    int subChoice = sc.nextInt();
                    sc.nextLine();

                    if (subChoice == 1) {
                        System.out.print("Enter new name: ");
                        name = sc.nextLine();
                        rm.updateRecord(id, name, null, null);
                    } else if (subChoice == 2) {
                        System.out.print("Enter new age: ");
                        age = sc.nextInt();
                        rm.updateRecord(id, null, age, null);
                    } else if (subChoice == 3) {
                        System.out.print("Enter new department: ");
                        dept = sc.nextLine();
                        rm.updateRecord(id, null, null, dept);
                    } else {
                        System.out.println("Invalid update option");
                    }
                    break;

                case 3:
                    System.out.print("Enter student ID: ");
                    id = sc.nextInt();
                    Student s = rm.searchRecord(id);
                    if (s != null) {
                        System.out.println("Record Found:");
                        System.out.println("ID: " + s.studentId +
                                ", NAME: " + s.studentName +
                                ", AGE: " + s.studentAge +
                                ", DEPARTMENT: " + s.studentDepartment);
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 4:
                    System.out.print("Enter student ID: ");
                    id = sc.nextInt();
                    rm.deleteRecord(id);
                    break;

                case 5:
                    rm.display();
                    break;

                case 6:
                    System.out.println("Have a good day..");
                    sc.close();
                    return;

                default:
                    System.out.println("Enter a valid option");
            }
        }
    }
}
