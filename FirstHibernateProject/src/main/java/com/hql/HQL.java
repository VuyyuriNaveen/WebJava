package com.hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.SelectionQuery;

import com.HibernateUtil;
import com.model.Employees;

public class HQL {
	
	public static void main(String[] args) {
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		//select(session);
		
		//selectWithWhere(session);
		
		//insert(session);
		//update(session);
		
		//delete(session);
	}



	private static void delete(Session session) {
		session.beginTransaction();
		MutationQuery mutationQuery = session.createMutationQuery("Delete from Employees where id=?1");
		mutationQuery.setParameter(1, 11);
		mutationQuery.executeUpdate();
		session.getTransaction().commit();
	}



	private static void update(Session session) {
		session.beginTransaction();
		MutationQuery mutationQuery = session.createMutationQuery("update Employees set name=?1 where id=?2");
		mutationQuery.setParameter(1, "Bhuvi");
		mutationQuery.setParameter(2, 10);
		mutationQuery.executeUpdate();
		
		session.getTransaction().commit();
	}



	private static void insert(Session session) {
		session.beginTransaction();
		MutationQuery mutationQuery = session.createMutationQuery("Insert into Employees(id,name) values(?1,?2)");
		
		mutationQuery.setParameter(1, 11);
		mutationQuery.setParameter(2, "Garg");
		
		
		mutationQuery.executeUpdate();
		
		session.getTransaction().commit();
	}



	private static void selectWithWhere(Session session) {
		SelectionQuery<Employees> query = session.createSelectionQuery("from Employees where id=?1 and name=?2",Employees.class);
		
		query.setParameter(1, 2);
		query.setParameter(2, "Bob Smith");
		List<Employees> list = query.list();
		System.out.println(list);
	}

	

	private static void select(Session session) {
		SelectionQuery<Employees> query = session.createSelectionQuery("from Employees",Employees.class);
		
		List<Employees> list = query.list();
		
		System.out.println(list);
	}

}
