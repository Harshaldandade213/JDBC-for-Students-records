package com.telusko.app;

import model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class LaunchFirstAPP {

    public static void main(String[] args) {
        // step 1 confn object
        Configuration config= new Configuration();

        // step2 configure hibernate.cfg.xml file tp configuration object
        config.configure();

        //step3 create SessionFactory Object
        SessionFactory sessionFactory= config.buildSessionFactory();

        //step4: get the Session Object from Session Factory
        Session session=sessionFactory.openSession();

        //step 5 begin transaction
        Transaction transaction=session.beginTransaction();

        Student student=new Student();
        student.setSid(1);
        student.setName("Harshal");
        student.setCity("pune");

        Student student2=new Student();
        student2.setSid(2);
        student2.setName("Prashant");
        student2.setCity("Mumbai");
        //
        session.save(student);
        session.save(student2);

        transaction.commit();

        session.close();
    }

}
