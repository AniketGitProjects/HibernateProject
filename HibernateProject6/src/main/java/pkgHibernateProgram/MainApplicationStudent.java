package pkgHibernateProgram;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApplicationStudent {
	
	public static void main(String[] args) {
		//Configuration
		System.out.println("Hibernate Initialization......");
		System.out.println("Hibernate Initialized Successfully");
		Configuration cfg = new Configuration();
		cfg.addAnnotatedClass(StudentDetails.class);
		cfg.configure("hibernate.cfg.xml");
		System.out.println("Configuration Loaded");
		
		//SessionFactory and Session code here
		SessionFactory sf = cfg.buildSessionFactory();
		Session ssn = sf.openSession();
		Transaction tx = ssn.beginTransaction();
		ssn.persist(new StudentDetails("Swapnil Joshi", "LLM", "FC College", 70.64, "Pune", 876543210L));
		tx.commit();
	}

}
