package File;

import Entity.*;
import java.io.*;

public class FileIO 
{
    private static final String DEPT_FILE = "File/Departments.txt";
    private static final String EMP_FILE = "File/Employees.txt";

    public static void loadFromFile(Department[] departments) 
    {
        try 
        {
            File deptFile = new File(DEPT_FILE);
            deptFile.getParentFile().mkdirs(); // make "File" folder if missing
            deptFile.createNewFile();

            File empFile = new File(EMP_FILE);
            empFile.createNewFile();

            // Read departments
            BufferedReader deptReader = new BufferedReader(new FileReader(deptFile));
            String line;
            int idx = 0;
            while ((line = deptReader.readLine()) != null && idx < departments.length) 
            {
                Department d = Department.fromString(line);
                if (d != null) 
                {
                    departments[idx++] = d;
                }
            }
            deptReader.close();

            // Read employees
            BufferedReader empReader = new BufferedReader(new FileReader(empFile));
            while ((line = empReader.readLine()) != null) 
            {
                String[] parts = line.split(",", 2);
                if (parts.length == 2) 
                {
                    int deptNo = Integer.parseInt(parts[0]);
                    Employee e = Employee.fromString(parts[1]);
                    for (Department d : departments) 
                    {
                        if (d != null && d.getDeptNo() == deptNo) 
                        {
                            d.insertEmployee(e);
                            break;
                        }
                    }
                }
            }
            empReader.close();
        } 
        catch (IOException e) 
        {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    public static void saveToFile(Department[] departments) 
    {
        try 
        {
            File deptFile = new File(DEPT_FILE);
            File empFile = new File(EMP_FILE);

            FileWriter deptWriter = new FileWriter(deptFile);
            FileWriter empWriter = new FileWriter(empFile);

            for (Department d : departments) 
            {
                if (d != null) 
                {
                    deptWriter.write(d.toString() + "\n");
                    for (Employee e : d.getEmployees()) 
                    {
                        if (e != null) 
                        {
                            empWriter.write(d.getDeptNo() + "," + e.toString() + "\n");
                        }
                    }
                }
            }

            deptWriter.close();
            empWriter.close();
        } 
        catch (IOException e) 
        {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}
