package com.nativeQry;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.NativeQuery;

import com.HibernateUtil;
import com.model.Employees;

public class NativeQueries {

	public static void main(String[] args) {
		
		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		Session session = sessionFactory.openSession();
		
		//nativeQ(session);
		//nativeMutationQ(session);
		
	
	}

	private static void nativeMutationQ(Session session) {
		session.beginTransaction();
		MutationQuery nativeMutationQuery = session.createNativeMutationQuery("insert into employees(id,name) values(?1,?2)");
		nativeMutationQuery.setParameter(1, 11);
		nativeMutationQuery.setParameter(2, "Garg");
		nativeMutationQuery.executeUpdate();
		session.getTransaction().commit();
	}

	private static void nativeQ(Session session) {
		NativeQuery<Employees> query = session.createNativeQuery("Select * from employees",Employees.class);
		List<Employees> list = query.list();
		System.out.println(list);
	}
	

}
