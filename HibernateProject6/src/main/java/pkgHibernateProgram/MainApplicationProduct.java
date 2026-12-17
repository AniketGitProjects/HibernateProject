package pkgHibernateProgram;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApplicationProduct {
	
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.addAnnotatedClass(ProductDetails.class);
		cfg.configure("hibernate.cfg.xml");
		System.out.println("Configuration Loaded");
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session ssn = sf.openSession();
		Transaction tx = ssn.beginTransaction();
		ssn.persist(new ProductDetails("Samsung Galaxy M35", "Electronics", "Samsung", 18999, 25, "1 Year"));
		tx.commit();
		ssn.close();
	}

}
