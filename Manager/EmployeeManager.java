package Manager;

import Entity.*;
import Interfaces.EmployeeManagerInterface;

public class EmployeeManager implements EmployeeManagerInterface 
{
    private Department[] departments;

    public EmployeeManager(Department[] departments) 
    {
        this.departments = departments;
    }

    @Override
    public void addEmployee(Employee e, int deptNo)
    {
        for (Department d : departments) 
        {
            if (d != null && d.getDeptNo() == deptNo) 
            {
                d.insertEmployee(e);
                return;
            }
        }
        throw new IllegalArgumentException("Department not found with DeptNo: " + deptNo);
    }

    @Override
    public void removeEmployee(int empId, int deptNo) 
    {
        for (Department d : departments) {
            if (d != null && d.getDeptNo() == deptNo) 
            {
                d.removeEmployee(empId);
                return;
            }
        }
        throw new IllegalArgumentException("Department not found with DeptNo: " + deptNo);
    }

    @Override
    public void updateEmployee(Employee e, int deptNo) 
    {
        for (Department d : departments) {
            if (d != null && d.getDeptNo() == deptNo)
            {
                d.updateEmployee(e);
                return;
            }
        }
        throw new IllegalArgumentException("Department not found with DeptNo: " + deptNo);
    }
}
