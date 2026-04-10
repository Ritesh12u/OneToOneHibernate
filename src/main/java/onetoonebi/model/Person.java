package onetoonebi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Person {
	@Id
	private long mobileNo;
	private String name;
	private String address;
	@OneToOne
	@JoinColumn(name = "aadhar_id")
	private Aadhar a;
	//generate getter and setter
	public long getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Aadhar getA() {
		return a;
	}
	public void setA(Aadhar a) {
		this.a = a;
	}
	//no argument constructor
	public Person() {
		
	}
	//Optional->
	public Person(long mobileNo, String name, String address) {
		super();
		this.mobileNo = mobileNo;
		this.name = name;
		this.address = address;
	}
	@Override
	public String toString() {
		return "Person [mobileNo=" + mobileNo + ", name=" + name + ", address=" + address + "]";
	}
	
}
