package org.example.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.example.entity.Employee;
import org.example.exception.EmployeeNotFoundEception;

import java.util.List;
import java.util.Scanner;

public class EmployeeService implements EmployeeImpl{

    public void InsertEmployee() {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();
        Scanner input = new Scanner(System.in);
        System.out.print("how many data u want to add: ");
        int data = input.nextInt();
        int max = 0;
        while (max < data) {
            System.out.print("enter the name ");
            String name = input.next();

            System.out.print("enter the email: ");
            String email = input.next();

            System.out.print("enter the salary: ");
            double salary = input.nextDouble();

            System.out.print("enter the department: ");
            String department = input.next();

            em.persist(new Employee(name, email, salary, department));
            max++;
        }
        transaction.commit();
        em.close();
        emf.close();
    }

    // 1st level catching
    public  void getEmployeeById() throws EmployeeNotFoundEception {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();

        Scanner input = new Scanner(System.in);
        System.out.print("which employee u want to fetch enter the employee id: ");
        int id = input.nextInt();

        Employee employee = em.find(Employee.class, id);
        if(employee == null) {
            throw  new EmployeeNotFoundEception("No Employee is Added or enter proper id ");
        }
        System.out.println(employee);
        Employee employee1 = em.find(Employee.class, id);

        System.out.println(employee1);
        em.close();
        emf.close();

    }
    public  void getByDepartment() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();
        Scanner input = new Scanner(System.in);
        String department = input.next();
        Employee employee = em.find(Employee.class, department);
        System.out.println(employee.toString());
        em.close();
        emf.close();

    }

//2nd level catching
    public void cachetwo() {
        Scanner input = new Scanner(System.in);
        System.out.print("how many id u want to fetch: ");
        int id = input.nextInt();
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");
        EntityManager em = emf.createEntityManager();


        Employee employee = em.find(Employee.class, id);
        System.out.println(employee);
        em.close();
        EntityManager em1 = emf.createEntityManager();
        Employee employee1 = em1.find(Employee.class, id);
        System.out.println(employee1);
        em1.close();
        emf.close();

    }

    public  void updateEmployeeByName() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();
        Scanner input = new Scanner(System.in);
        System.out.print("which  data u want to update: ");
        int data = input.nextInt();
        Employee employee = em.find(Employee.class, data);
        System.out.println("enter the updated name :");
        String name = input.next();
        employee.setEmployeename(name);
        em.merge(employee);
        em.getTransaction().commit();
        em.close();
        emf.close();
    }

    public void deleteEmployeeById() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPersistenceUnit");
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();
        Scanner input = new Scanner(System.in);
        System.out.print("which  data u want to delete: ");
        int data = input.nextInt();
        Employee employee = em.find(Employee.class, data);
        em.remove(employee);

    }

    public  void getAllEmployee() {

        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("myPersistenceUnit");
        for (int i=0;i<2;i++){


            EntityManager em = entityManagerFactory.createEntityManager();

            List<Employee> list = em.createQuery(
                            "SELECT e FROM Employee e", Employee.class)
                    .setHint("org.hibernate.cacheable", true)
                    .getResultList();

            System.out.println("\n---- All Employees ----");
            list.forEach(System.out::println);
            em.close();
        }
        entityManagerFactory.close();

    }



    }


