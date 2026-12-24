package Interfaces;

import Entity.Department;

public interface DepartmentManagerInterface 
{
    void addDepartment(Department d);
    void removeDepartment(int deptNo);
    Department[] getDepartments();
}
