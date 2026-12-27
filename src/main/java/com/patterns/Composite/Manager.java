package com.patterns.Composite;

import java.util.ArrayList;
import java.util.List;


public class Manager implements Employee {

    private final String name ;
   private final List<Employee>  employees = new ArrayList<>();

    Manager(String name){
        this.name = name;
    }
    @Override
    public void showDetails() {
        System.out.println("Manager name :" + name);
        for(Employee employee : employees){
            System.out.println();
            employee.showDetails();
        }
    }

    @Override
    public int getEmployeeCount() {
        int totalEmployee = 1;
        for(Employee employee : employees){
            totalEmployee += employee.getEmployeeCount();
        }
        return totalEmployee;
    }

    @Override
    public Employee findEmployee(String name) {
       if(this.name.equals(name)){
           return this;
       }
       for(Employee employee : employees){
           Employee result = employee.findEmployee(name);
           if(result != null){
               return result;
           }
       }
       return null;
    }


    public boolean addEmployee( Employee employee){
        return employees.add(employee);
    }

    public boolean removeEmployee(Employee employee){
        return employees.remove(employee);
    }

}
