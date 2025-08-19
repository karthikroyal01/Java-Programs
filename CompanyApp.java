import java.util.*;

class EmployeeDetails {
    String name;
    String gender;
    int age;
    int emp_id;
    int salary;

    void takeInput(Scanner sc) {
        System.out.print("Enter name: ");
        name = sc.next();
        System.out.print("Enter age: ");
        age = sc.nextInt();
        System.out.print("Enter gender: ");
        gender = sc.next();
        System.out.print("Enter employee id: ");
        emp_id = sc.nextInt();
    }

    void enterSalary(Scanner sc, int min, int max, String deptName) {
        while (true) {
            System.out.print("Enter Salary: ");
            salary = sc.nextInt();
            if (salary >= min && salary <= max) {
                System.out.println("!--------------------------!");
                System.out.println("One employee is added to " + deptName);
                System.out.println("!--------------------------!");
                break;
            } else {
                System.out.println("Please enter salary between " + min + " and " + max);
            }
        }
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Employee ID: " + emp_id);
        System.out.println("Salary: " + salary);
    }
}

public class CompanyApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<EmployeeDetails> hrList = new ArrayList<>();
        ArrayList<EmployeeDetails> financeList = new ArrayList<>();
        ArrayList<EmployeeDetails> techList = new ArrayList<>();
        ArrayList<EmployeeDetails> opList = new ArrayList<>();

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n========== Departments =============");
            System.out.println("1. HR Department");
            System.out.println("2. Financial Department");
            System.out.println("3. Technical Department");
            System.out.println("4. Operational Department");
            System.out.println("5. Display All Details");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    EmployeeDetails emp = new EmployeeDetails();
                    emp.takeInput(sc);
                    emp.enterSalary(sc, 20000, 50000, "HR Department");
                    hrList.add(emp);
                    break;
                }
                case 2: {
                    EmployeeDetails emp = new EmployeeDetails();
                    emp.takeInput(sc);
                    emp.enterSalary(sc, 50000, 100000, "Financial Department");
                    financeList.add(emp);
                    break;
                }
                case 3: {
                    EmployeeDetails emp = new EmployeeDetails();
                    emp.takeInput(sc);
                    emp.enterSalary(sc, 100000, 200000, "Technical Department");
                    techList.add(emp);
                    break;
                }
                case 4: {
                    EmployeeDetails emp = new EmployeeDetails();
                    emp.takeInput(sc);
                    emp.enterSalary(sc, 60000, 80000, "Operational Department");
                    opList.add(emp);
                    break;
                }
                case 5:
                    showDepartment("HR Department", hrList);
                    showDepartment("Finance Department", financeList);
                    showDepartment("Technical Department", techList);
                    showDepartment("Operational Department", opList);
                    break;
                case 6:
                    isRunning = false;
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice...");
            }
        }
        sc.close();
    }

    static void showDepartment(String deptName, ArrayList<EmployeeDetails> list) {
        System.out.println("\n--- " + deptName + " ---");
        if (list.isEmpty()) {
            System.out.println("No employees.");
        } else {
            for (EmployeeDetails d : list) {
                d.displayDetails();
                System.out.println("------------------");
            }
        }
    }
}
