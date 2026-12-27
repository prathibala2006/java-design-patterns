package com.patterns.Composite;

public class Test {

    public static void main(String[] args) {

        Manager ceo = new Manager("CEO");

        Manager engineering = new Manager("Engineering Manager");
        Manager hr = new Manager("HR Manager");

        Developer developer1 =
                new Developer("Arun", "Java Developer");

        Developer developer2 =
                new Developer("Kumar", "Python Developer");

        Developer developer3 =
                new Developer("Priya", "HR Executive");

        // Add developers to managers
        engineering.addEmployee(developer1);
        engineering.addEmployee(developer2);

        hr.addEmployee(developer3);

        // Add managers to CEO
        ceo.addEmployee(engineering);
        ceo.addEmployee(hr);

        // Search employee

        Employee result = developer2.findEmployee("Arun");

        if (result != null) {
            System.out.println("Employee Found!");
            result.showDetails();
        } else {
            System.out.println("Employee Not Found!");
        }
    }
}