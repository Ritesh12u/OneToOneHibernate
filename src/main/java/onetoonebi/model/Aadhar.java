package onetoonebi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Aadhar {
	@Id
	private long aadharID;
	@OneToOne(mappedBy = "a")
	private Person p;
	public long getAadharID() {
		return aadharID;
	}
	public void setAadharID(long aadharID) {
		this.aadharID = aadharID;
	}
	public Person getP() {
		return p;
	}
	public void setP(Person p) {
		this.p = p;
	}
	public Aadhar() {
		
	}
	public Aadhar(long aadharID) {
		super();
		this.aadharID = aadharID;
	}
	@Override
	public String toString() {
		return "Aadhar [aadharID=" + aadharID + "]";
	}
	/*
	 * Use OneToOne DB and :
	 * 1)Insert both atleast 2 Aadhar records and 2 person records 
	 * 2)Use Aadhar id to fetch person and update the address
	 */
}
