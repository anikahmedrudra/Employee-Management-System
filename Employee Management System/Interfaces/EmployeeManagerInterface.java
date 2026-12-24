package Interfaces;

import Entity.Employee;

public interface EmployeeManagerInterface 
{
    void addEmployee(Employee e, int deptNo);
    void removeEmployee(int empId, int deptNo);
    void updateEmployee(Employee e, int deptNo);
}
