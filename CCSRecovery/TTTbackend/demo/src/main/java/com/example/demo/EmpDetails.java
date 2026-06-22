package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity@Table(name="EMP_DETAILS")
public class EmpDetails{

    @Id
    private Long empId;
    private String empName;
    private Integer age;
    private String deptId;
    @SuppressWarnings("unused")
    private String empRole;
     private Double salary;

    public Long getEmpId(){
        return empId;
    }
    public void setEmpId(Long empId)
     {
    this.empId = empId;
}

    public String getEmpName() { return empName;}
    public void setEmpName(String empName) {this.empName=empName;}

    public Integer getAge() {return age;}
    public void setAge(Integer age){this.age=age;}

    public String getDeptId() {return deptId;}
    public void setDeptId(String deptId) {this.deptId=deptId;}

  public String getEmpRole() {
    return this.empRole;
}

    public void setEmpRole(String empRole) {
    this.empRole = empRole;
}


    public Double getSalary() {return salary;}
    public void setSalary(Double salary) {this.salary=salary;}

    

   

     

}
