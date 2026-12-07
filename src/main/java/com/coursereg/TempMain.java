package com.coursereg;
import com.coursereg.model.Course;
import com.coursereg.model.Department;
import org.hibernate.Hibernate;
import org.hibernate.SessionFactory;
import com.coursereg.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;


public class TempMain {
    public static void main(String[] args)
    {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

        String dept_name = "Computing Sciences";
        String dept_title = "CS";

        String course_code_1 = "MT0104";
        String course_title_1 = "Calculus";
        int credit_hours_1 = 2;

        Course calculus = new Course(course_code_1, course_title_1, credit_hours_1);

        String course_code_2 = "CS2002";
        String course_title_2 = "Programming Fundamentals";
        int credit_hours_2 = 3;

        Course PF = new Course(course_code_2,course_title_2, credit_hours_2);

        Department Computing = new Department(dept_name,dept_title);

        Computing.addCourse(calculus);
        Computing.addCourse(PF);
        Department dept = null;
        try(Session session = sessionFactory.openSession())
        {
            Transaction tx = session.beginTransaction();
            try {
                session.persist(Computing);
                tx.commit();

                System.out.println("Department with id " + Computing.getId() + " was added sucessfully. ");
            }
            catch(Exception e) {
                System.out.println("An error encountered: " + e.getMessage());
            }
        }

        try(Session newSession = sessionFactory.openSession())
        {
            dept = newSession.get(Department.class, Computing.getId());
            Hibernate.initialize(dept.getCourses());   // import org.hibernate.Hibernate            Hibernate.initialize(dept.getCourses());   // import org.hibernate.Hibernate
            if (dept != null)
            {
                System.out.println("Department with ID: "+ Computing.getId() + " found, Details include: ");

            }
            else {
                System.out.println("No Department with id: " + Computing.getId() + " exists. ");
            }
        }
        finally
        {
            sessionFactory.close();
        }
        dept.printDetails();

        HibernateUtil.shutdown();
        return;
    }


}
