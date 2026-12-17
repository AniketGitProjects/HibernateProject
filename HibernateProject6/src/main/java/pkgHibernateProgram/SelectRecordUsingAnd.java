package pkgHibernateProgram;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class SelectRecordUsingAnd {
	public static void main(String[] args) {
		//Configuration
		Configuration cfg = new Configuration();
		cfg.addAnnotatedClass(ProductDetails.class);
		cfg.configure("hibernate.cfg.xml");
		System.out.println("Configuration Loaded");
		
		//SessionFactory and Session
		SessionFactory sf = cfg.buildSessionFactory();
		Session ssn = sf.openSession();
		Transaction tx = ssn.beginTransaction();
		List<ProductDetails > p1 = ssn.createSelectionQuery("From ProductDetails where productName = :productName AND category = :category", ProductDetails.class).setParameter("productName", "Samsung Galaxy M35").setParameter("category", "Electronics").getResultList();
		System.out.println("Total Records Found are : " + p1.size());
		for(ProductDetails pd : p1) {
			System.out.println(pd.getId() + " " + pd.getProductName() + " "  + pd.getPrice() + " " + pd.getCategory() + " " + pd.getBrand() + " " + pd.getStock() + " " + pd.getWarranty());
		}
		tx.commit();
		
	}

}
