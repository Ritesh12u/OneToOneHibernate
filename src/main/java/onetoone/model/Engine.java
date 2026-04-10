package onetoone.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Engine {
	@Id
	private int engineId;
	private double hp;
	private String engineType;
	//public getter and setter
	public int getEngineId() {
		return engineId;
	}
	public void setEngineId(int engineId) {
		this.engineId = engineId;
	}
	public double getHp() {
		return hp;
	}
	public void setHp(double hp) {
		this.hp = hp;
	}
	public String getEngineType() {
		return engineType;
	}
	public void setEngineType(String engineType) {
		this.engineType = engineType;
	}
	//create no argument constructor
	public Engine() {
		
	}
	//create parameterized constructor->Optional
	public Engine(int engineId, double hp, String engineType) {
		super();
		this.engineId = engineId;
		this.hp = hp;
		this.engineType = engineType;
	}
	//Override toString() method-> It is also optional
	@Override
	public String toString() {
		return "Engine [engineId=" + engineId + ", hp=" + hp + ", engineType=" + engineType + "]";
	}
	
}
