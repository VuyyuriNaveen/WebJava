package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.model.Employees;

public class Application {
	
	public static void main(String[] args) {
	/*	
		Configuration cfg =new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClasses(Employees.class);
		SessionFactory sessionFactory=cfg.buildSessionFactory();
		*/
		//insertData();
		//getData();
		//updateData();
		deleteData();
	}
	private static void insertData() {
		SessionFactory sessionFactory=HibernateUtil.getSessionFactory();
		
		Session session=sessionFactory.openSession();
		
		Employees emp=new Employees(10,"MANI",10000.00);
		session.beginTransaction();
		
		session.persist(emp);
		
		session.getTransaction().commit();
		System.out.println("Inserted..");
	}
	public static void getData() {
		SessionFactory sessionFactory=HibernateUtil.getSessionFactory();
		
		Session session=sessionFactory.openSession();
		
		Employees emp=session.find(Employees.class, 1);
		System.out.println(emp);
		
	}
	public static void updateData() {
		
		SessionFactory sessionFactory=HibernateUtil.getSessionFactory();
		Session session=sessionFactory.openSession();
		
		session.find(Employees.class,9);
		
		Employees emp=new Employees();
		
		emp.setSalary(55000.00);
		session.beginTransaction();
		session.merge(emp);
		session.getTransaction().commit();
		
	}
	public static void deleteData() {
	    SessionFactory sessionFactory=HibernateUtil.getSessionFactory();
	    Session session=sessionFactory.openSession();
	    
	    Employees emp=new Employees(0,"",0);
	    
	    session.beginTransaction();
	    
	    session.remove(emp);
	    
	    session.getTransaction().commit();
	    
	    
	
	}

}
