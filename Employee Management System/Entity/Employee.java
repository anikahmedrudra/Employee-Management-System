package Entity;

public class Employee 
{
    private int id;
    private String name;
    private String position;
    private double salary;

    public Employee() 
    {

    }

    public Employee(int id, String name, String position, double salary) 
    {
        this.id = id;
        this.name = name;
        this.position = position;
        this.salary = salary;
    }

    public void setId(int id) 
    {
        this.id = id;
    }
    public int getId() 
    {
        return id;
    }

    public void setName(String name) 
    {
        this.name = name;
    }
    public String getName() 
    {
        return name;
    }

    public void setPosition(String position) 
    { 
        this.position = position; 
    }
    public String getPosition() 
    { 
        return position; 
    }

    public void setSalary(double salary) 
    { 
        this.salary = salary; 
    }
    public double getSalary() 
    { 
        return salary; 
    }

    @Override
    public String toString() 
    {
        return id + "," + name + "," + position + "," + salary;
    }

    public static Employee fromString(String str) 
    {
        try 
        {
            String[] parts = str.split(",");
            if (parts.length == 4) 
            {
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                String position = parts[2];
                double salary = Double.parseDouble(parts[3]);
                return new Employee(id, name, position, salary);
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return null;
    }
}
