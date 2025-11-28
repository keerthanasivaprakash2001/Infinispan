package org.example.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Cacheable
@org.hibernate.annotations.Cache(
        usage = CacheConcurrencyStrategy.READ_WRITE,
        region = "Employee"
)
@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Employeeid;
     private String Employeename;
    private String Employeeemail;
    private Double Employeesalary;
    private String Employeedepartment;

    public Employee() {

    }

    public Employee(String employeename, String employeeemail, Double employeesalary, String employeedepartment) {

        Employeename = employeename;
        Employeeemail = employeeemail;
        Employeesalary = employeesalary;
        Employeedepartment = employeedepartment;
    }

    public Integer getEmployeeid() {
        return Employeeid;
    }

    public void setEmployeeid(Integer employeeid) {
        Employeeid = employeeid;
    }

    public String getEmployeename() {
        return Employeename;
    }

    public void setEmployeename(String employeename) {
        Employeename = employeename;
    }

    public String getEmployeeemail() {
        return Employeeemail;
    }

    public void setEmployeeemail(String employeeemail) {
        Employeeemail = employeeemail;
    }

    public Double getEmployeesalary() {
        return Employeesalary;
    }

    public void setEmployeesalary(Double employeesalary) {
        Employeesalary = employeesalary;
    }

    public String getEmployeedepartment() {
        return Employeedepartment;
    }

    public void setEmployeedepartment(String employeedepartment) {
        Employeedepartment = employeedepartment;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "Employeeid=" + Employeeid +
                ", Employeename='" + Employeename + '\'' +
                ", Employeeemail='" + Employeeemail + '\'' +
                ", Employeesalary=" + Employeesalary +
                ", Employeedepartment='" + Employeedepartment + '\'' +
                '}';
    }
}


