package org.example;

import org.example.exception.ChoiceException;
import org.example.exception.EmployeeNotFoundEception;
import org.example.service.EmployeeService;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
    public class App
    {
        public static void main( String[] args )  {
            Scanner sc=new Scanner(System.in);

            EmployeeService s=new EmployeeService();

            while (true) {
                try{
                    org.example.App.service();
                    int choice = sc.nextInt();
                    switch (choice) {
                        case 1:
                            s.InsertEmployee();
                            break;
                        case 2:
                            try {
                                s.getEmployeeById();
                            } catch (EmployeeNotFoundEception e) {
                                System.out.println(e.getMessage());

                            }
                            break;

                        case 3:
                            s.getByDepartment();
                            break;
                        case 4:
                            s.updateEmployeeByName();
                            break;
                        case 5:
                            s.deleteEmployeeById();
                            break;
                        case 6:
                            s.getAllEmployee();
                            break;

                        case 7:
                            s.cachetwo();
                            break;
                        case 8:
                            System.out.println("goodbye");
                            return;
                        default:
                            throw new ChoiceException("Please choose choice between  1-8");
                    }


                }catch (ChoiceException e){
                    System.out.println(e.getMessage());
                }
            }
        }
        public static void service(){
            System.out.println("which operation you want to perform?:");
            System.out.println("1.Insert The Employee");
            System.out.println("2.Get Employee by Id");
            System.out.println("3.Get Employee by Name");
            System.out.println("4.Update Employee by Name");
            System.out.println("5.Delete Employee by Id");
            System.out.println("6.Get all Employee");
            System.out.println("7.2nd level caching");
            System.out.println("8.Exit");
        }
    }




