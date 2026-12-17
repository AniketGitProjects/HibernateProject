package pkgHibernateProgram;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;


@Entity
@Table(name="prod_Record")
public class ProductDetails {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	@Column(name = "prod_name", length = 60)
	String productName;
	@Column(name = "prod_category" , length = 50, nullable = false)
	String category;
	@Column(name = "prod_brand", length = 80, unique = true)
	String brand;
	@Column(name = "prod_price", unique = true)
	int price;
	@Column(unique = true)
	int stock;
	@Column(name = "prod_warranty", length = 70)
	String warranty;
	
	@Transient
	int barcodeNo;
	
	//Default constructor / Non Parameterized Constructor
	public ProductDetails() {
		
	}

	//Parameterized Constructor
	public ProductDetails( String productName, String category, String brand, int price, int stock,
			String warranty) {
		super();
		this.productName = productName;
		this.category = category;
		this.brand = brand;
		this.price = price;
		this.stock = stock;
		this.warranty = warranty;
	}

	
	//Getters and Setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public String getWarranty() {
		return warranty;
	}

	public void setWarranty(String warranty) {
		this.warranty = warranty;
	}
	
	
	
	
	
	
	
	

}
