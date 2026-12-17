package pkgHibernateProgram;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "StudentRecord")
public class StudentDetails {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int id;
	@Column(name = "stud_name")
	String name;
	@Column(name = "stud_course", length = 50, nullable = false)
	String course;
	@Column(name = "stud_college", length = 100, unique = true)
	String college;
	@Column(name = "stud_percentage", length = 50)
	double percentage;
	@Column(name = "stud_city",  length = 80)
	String city;
	@Column(name = "stud_mobileNo" , unique = true)
	long mobileNo;
	
	@Transient
	String age;
	
	//Default / Non - Parameterized Constructor
	public StudentDetails() {	
	}

	
	//Parameterized Constructor
	public StudentDetails(String name, String course, String college, double percentage, String city,
			long mobileNo) {
		super();
		this.name = name;
		this.course = course;
		this.college = college;
		this.percentage = percentage;
		this.city = city;
		this.mobileNo = mobileNo;
	}

	
	
//Getters and Setters
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getCourse() {
		return course;
	}


	public void setCourse(String course) {
		this.course = course;
	}


	public String getCollege() {
		return college;
	}


	public void setCollege(String college) {
		this.college = college;
	}


	public double getPercentage() {
		return percentage;
	}


	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}


	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
	}


	public long getMobileNo() {
		return mobileNo;
	}


	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}
	
	
	
	
	

}
