package com.telusko.app;

import model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//import java.lang.module.Configuration;

public class LaunchDelete
{
    public static void main(String[] args)
    {
        Configuration config= new Configuration();
        config.configure();

        SessionFactory sessionFactory= config.buildSessionFactory();
        Session session=sessionFactory.openSession();

        Student student1= session.get(Student.class, 5);
        Student student2=session.get(Student.class, 1);


        Transaction transaction=session.beginTransaction();
        if(student2.getSid() >= student1.getSid()){
            session.delete(student1);
        }
        else {
            session.delete(student2);
        }
        //session.delete(student1);

        transaction.commit();

        session.close();

        sessionFactory.close();

    }
}
