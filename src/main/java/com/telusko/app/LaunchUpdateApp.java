package com.telusko.app;

import model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//import java.lang.module.Configuration;

public class LaunchUpdateApp
{
    public static void main(String[] args)
    {
        Configuration config= new Configuration();
        config.configure();

        SessionFactory sessionFactory= config.buildSessionFactory();
        Session session=sessionFactory.openSession();

        Student student1=new Student();
        student1.setSid(1);
        student1.setName("the great Harshal");
        student1.setCity("NewYork City");

        Transaction transaction=session.beginTransaction();
        session.merge(student1);
        transaction.commit();
        session.close();
        sessionFactory.close();

    }
}
