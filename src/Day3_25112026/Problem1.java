package Day3_25112026;

import dto.EmployeeDTO;
import entity.Employee;

import java.util.List;
import java.util.stream.Collectors;

public class Problem1 {
    /*
    Transform Employee Objects Into Employee DTO

     */
    public static void main(String[] args) {

        Employee employee1=new Employee();
        employee1.setEmployeeId("1");
        employee1.setEmployeeName("Rushikesh");
        employee1.setEmployeeContactNumber("8552869957");
        employee1.setEmployeeSalary("100000");
        employee1.setIsActive(false);

        Employee employee2=new Employee();
        employee2.setEmployeeId("2");
        employee2.setEmployeeName("Madan");
        employee2.setEmployeeContactNumber("8552869958");
        employee2.setEmployeeSalary("1000000");
        employee2.setIsActive(true);

        List<Employee> listOfEmployee=List.of(employee1,employee2);

        List<EmployeeDTO> listOfEmployeeDTO=listOfEmployee.stream().map(employee->
        {
               EmployeeDTO employeeDTO=new EmployeeDTO();
               employeeDTO.setEmployeeId(employee.getEmployeeId());
            employeeDTO.setEmployeeName(employee.getEmployeeName());
            employeeDTO.setEmployeeSalary(employee.getEmployeeSalary());
            employeeDTO.setEmployeeContactNumber(employee.getEmployeeContactNumber());
            employeeDTO.setIsActive(employee.getIsActive());
          return employeeDTO;
        }).collect(Collectors.toList());

listOfEmployeeDTO.forEach(System.out::println);

/*
PRoblem2 :
Could you please give me list of active employees from employeeDto list?

 */

        List<EmployeeDTO> activeEmployeeList=listOfEmployeeDTO.stream().filter(employeeDTO -> employeeDTO.getIsActive()==true)
                .collect(Collectors.toList());

        activeEmployeeList.forEach(System.out::println);

    }

}
