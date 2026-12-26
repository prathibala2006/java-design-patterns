package com.patterns.composite;

public class Developer implements  Employee {

    private String name ;
    private String role ;

    Developer(String name, String role){
        this.name = name;
        this.role = role;
    }
    @Override
    public void showDetails() {

        System.out.println("Name " + name);
        System.out.println("Role " +role);
    }

    @Override
    public int getEmployeeCount() {
        return 1;
    }


    @Override
    public Employee findEmployee(String name) {
        if(this.name.equalsIgnoreCase(name))
            return this;
        return null;
    }


}
