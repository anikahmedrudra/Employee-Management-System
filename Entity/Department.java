package Entity;

public class Department 
{
    private int deptNo;
    private String name;
    private Employee[] employees;

    public Department() 
    {
        employees = new Employee[20];
    }

    public Department(int deptNo, String name) 
    {
        this.deptNo = deptNo;
        this.name = name;
        employees = new Employee[20];
    }

    public void setDeptNo(int deptNo) 
    {
        this.deptNo = deptNo;
    }
    public int getDeptNo() 
    {
        return deptNo;
    }

    public void setName(String name) 
    {
        this.name = name;
    }
    public String getName()
    {
        return name;
    }

    public Employee[] getEmployees() 
    {
        return employees;
    }

    public void insertEmployee(Employee e) 
    {
        for (int i = 0; i < employees.length; i++) 
        {
            if (employees[i] == null) 
            {
                employees[i] = e;
                return;
            }
        }
    }

    public void removeEmployee(int id) 
    {
        for (int i = 0; i < employees.length; i++) 
        {
            if (employees[i] != null && employees[i].getId() == id) 
            {
                employees[i] = null;
                return;
            }
        }
    }

    public void updateEmployee(Employee updated) 
    {
        for (int i = 0; i < employees.length; i++) 
        {
            if (employees[i] != null && employees[i].getId() == updated.getId()) 
            {
                employees[i] = updated;
                return;
            }
        }
    }

    @Override
    public String toString()
    {
        return deptNo + "," + name;
    }

    public static Department fromString(String str)
    {
        try
        {
            String[] parts = str.split(",");
            if (parts.length == 2)
            {
                int deptNo = Integer.parseInt(parts[0]);
                String name = parts[1];
                return new Department(deptNo, name);
            }
        }
        catch (Exception e) 
        {
            e.printStackTrace();
        }
        return null;
    }
    
}
