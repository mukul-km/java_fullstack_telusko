package org.example;

/*  Hibernate Steps
    1. Create pojo class (Student.java) and use @annotation for entity and id
    2. Create configuration (and setup hibernat.cgf.xml)
    3. Add pojo class
    4. configure configuration
    5. build session factory (heavy object)
    6. open session for handling data
    7. create transaction (for manual data)
    8. persist data
    9. commit the data to database
    10. close session and session factory
 */

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    static void main() {
        Student s1 = new Student();
        s1.setsNo(1);
        s1.setsName("Mukul");
        s1.setsAge(23);

//        Configuration configuration = new Configuration();
//        configuration.addAnnotatedClass(org.example.Student.class);
//        configuration.configure();

//        SessionFactory sessionFactory = configuration.buildSessionFactory();
        SessionFactory sessionFactory = new Configuration()
                .addAnnotatedClass(org.example.Student.class)
                .configure()
                .buildSessionFactory();

        Session session = sessionFactory.openSession();

        Transaction transaction = session.beginTransaction();
        session.persist(s1);
        transaction.commit();

        session.close();
        sessionFactory.close();

        System.out.println(s1);
    }
}
