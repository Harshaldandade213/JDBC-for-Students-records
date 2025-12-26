package com.telusko.app;

import model.Student;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
//import java.lang.module.Configuration;

public class LaunchAppBetter {

    public static void main(String[] args) {

        Configuration config =null;
        SessionFactory sessionFactory =null;
        Session session =null;
        Transaction transaction =null;
        boolean flag=false;

        config=new  Configuration();
        config.configure();
        sessionFactory=config.buildSessionFactory();
        session=sessionFactory.openSession();

        Student student1=new Student();
        student1.setSid(5);
        student1.setName("Ramesh");
        student1.setCity("pune");

        try
        {
            transaction=session.beginTransaction();
            session.persist(student1);
            flag=true;
        }
        catch (HibernateException e)
        {
            e.printStackTrace();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        finally {
            if(flag){
                transaction.commit();
            }
            else {
                transaction.rollback();
            }

            session.close();
            sessionFactory.close();
        }

    }
}
