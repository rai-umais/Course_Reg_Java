package com.coursereg;

import com.coursereg.model.Student;
import com.coursereg.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import java.time.LocalDate;


import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {

        //Scanner scanner = new Scanner(System.in);

        System.out.println("Hello and welcome!");

        //System.out.println("Enter the name: ");
        //name = scanner.nextLine();


        //System.out.println ("Enter the email: ");
        //email = scanner.nextLine();

        //String dateInput;

        //System.out.println("Enter the date of enrollment (dd/mm/yyyy): ");
        //dateInput = scanner.nextLine();

        //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");


        //try {
            //enrollment_date = LocalDate.parse(dateInput, formatter);
        //} catch (DateTimeParseException e) {
        //    System.out.println("Date or Time could not be loaded");
         //   return; // Exits main() so Student is never created with a null date
       // } finally {
        //    scanner.close();
        //}
        String name = "Umais";
        String email = "rai@gmail.com";
        LocalDate enrollment_date = LocalDate.now();


        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

        Student student = new Student(name, email, enrollment_date);

        System.out.print(student.getId());

        Transaction transaction = null;
        try(Session session = sessionFactory.openSession())
        {
            transaction = session.beginTransaction();
            try
            {
                session.persist(student);
                transaction.commit();
            }
            catch (Exception e)
            {
                System.out.println("There was an issue in making this transaction: " + e.getMessage());
            }


            System.out.println("Student with ID (" + student.getId() + ") was saved successfully");
        }


        try(Session newSession = sessionFactory.openSession())
        {
            Student fetchedStudent = newSession.get(Student.class, student.getId());
            if(fetchedStudent != null)
            {
                System.out.println("Student was fetched - Details \nID: " + fetchedStudent.getId() + "\nName: " + fetchedStudent.getName() + "\nEmail: " + fetchedStudent.getEmail() + "\nEnrollment Date: " + fetchedStudent.getEnrollmentDate());
            }
            else {
                System.out.println("No student found with ID: " + student.getId());
            }
        }
        finally {
            sessionFactory.close();
        }

        HibernateUtil.shutdown();
        return;
    }
}