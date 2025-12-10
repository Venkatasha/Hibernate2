package com.kodnest.SecondHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
		
		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		
		System.out.println("Enter the id of student to be deleted");
		int id = sc.nextInt();
		
		student s1 = session.get(student.class, id);
		
		if (s1 != null) {
			session.remove(s1);
			System.out.println("Student deleted successfully");
		} else
			System.out.println("Student doesnt exist");

		transaction.commit();
		session.close();
		factory.close();  
    }
}
