package org.crud;

import org.crud.model.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class App
{
    public static void main( String[] args )
    {
        Configuration cfg=new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        //save employee
        /*Employee employee=new Employee();
        employee.setAge(1);
        employee.setName("Sid");
        employee.setSalary(200000);
        employee.setAge(22);
        session.persist(employee);*/

        //fetch all employee
        /*List<Employee> employees =
                session.createQuery("from Employee", Employee.class)
                        .getResultList();

        employees.forEach(System.out::println);*/

        //Updating value
        /*Employee employee = session.find(Employee.class, 2);
        employee.setName("Raju");
        employee.setAge(23);
        employee.setSalary(100000);
        session.persist(employee);*/

        //search employee
        /*Employee employee=session.find(Employee.class,2);
        System.out.println(employee);*/

        //Delete Employee
        /*Employee employee=session.find(Employee.class,2);
        session.remove(employee);*/

        //1st level Caching
        /*Employee emp=session.find(Employee.class,1);
        System.out.println(emp);
        Employee employee=session.find(Employee.class,1);
        System.out.println(employee);*/

        //2nd level cache
        /*Employee emp = session.find(Employee.class, 1);
        System.out.println(emp);
        tx.commit();
        session.close();

        Session s = factory.openSession();
        Transaction tx1 = s.beginTransaction();

        Employee em1 = s.get(Employee.class, 1);
        System.out.println(em1);

        tx1.commit();
        s.close();
        factory.close();*/

    }
}
