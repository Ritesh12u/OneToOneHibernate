package onetoone.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Car {
	@Id
	@Column(name = "model_no")
	private int modelNo;
	private String brand;
	private double price;
	//to establish connection between Car and Engine first
	//we need to  Engine type  variable inside car class
	//class ->on top of this variable we need to add @ OneToOne 
	@OneToOne
	private Engine e;
	//generate getter and setter
	public int getModelNo() {
		return modelNo;
	}
	public void setModelNo(int modelNo) {
		this.modelNo = modelNo;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public Engine getE() {
		return e;
	}
	public void setE(Engine e) {
		this.e = e;
	}
	//create no argument contractor
	
	public Car() {
		
	}
	//Optional -? generate parameterized constructor and toString method
	public Car(int modelNo, String brand, double price) {
		super();
		this.modelNo = modelNo;
		this.brand = brand;
		this.price = price;
	}
	//toString
	@Override
	public String toString() {
		return "Car [modelNo=" + modelNo + ", brand=" + brand + ", price=" + price + "]";
	}
	
}
