class Employee {

    private String first_name, last_name;
    double income;

    Employee(String name1, String name2, double income) {
        this.income = income;
        this.first_name = name1;
        this.last_name = name2;
    }

    String getFirst_name() { return this.first_name; }
    String getLast_name() { return last_name; }
    double getIncome() { return income; }

    void setFirst_name(String name) { this.first_name = name; }
    void setLast_name(String name) { this.last_name = name; }
    void setIncome(double income) {
        if (income > 0) this.income = income + 0.1*income;
    }
    void display_info(){
        System.out.println("the name of the employee: " + first_name + " " + last_name);
        System.out.println("annual income: " + income);
    }
}

public class Main {
    public static void main(String[] args) {
        // used AI to create objects (skipping the redundant parts)
        Employee emp1 = new Employee("John", "Doe", 5000.0);
        Employee emp2 = new Employee("Jane", "Austin", 6000.0);
        emp1.setIncome(5000.0);
        emp2.setIncome(6000.0);

        emp1.display_info();
        System.out.println();
        emp2.display_info();
    }
}