package Manager;

import Entity.Department;
import Interfaces.DepartmentManagerInterface;

public class DepartmentManager implements DepartmentManagerInterface 
{
    private Department[] departments;

    public DepartmentManager() 
    {
        departments = new Department[50];
    }

    @Override
    public void addDepartment(Department d) 
    {
        for (int i = 0; i < departments.length; i++) 
        {
            if (departments[i] == null) {
                departments[i] = d;
                return;
            }
        }
    }

    @Override
    public void removeDepartment(int deptNo) 
    {
        for (int i = 0; i < departments.length; i++) 
        {
            if (departments[i] != null && departments[i].getDeptNo() == deptNo) 
            {
                departments[i] = null;
                return;
            }
        }
    }

    @Override
    public Department[] getDepartments() 
    {
        return departments;
    }
}
