package onetoone.crud;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import onetoone.model.Car;
import onetoone.model.Engine;

public class TestToSave {
	/*
	 * Save -> car and Engine records(data)
	 * For saving most recommended practice is using persist 
	 */
	public static void main(String[] args) {
		//create EntityManagerFactory 
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("ritesh");
		//create EntityMnager to perform CRUD
		EntityManager em = emf.createEntityManager();
		//create EntityTransaction object 
		EntityTransaction et = em.getTransaction();
		//create Car and Engine objects 
		Car c = new Car(2, "TATA", 700000);
		Engine e = new Engine(102, 123, "Disel");
		//If we want to establish connection between car and Engine object 
		//use setEngine method of car object
		//and pass the Engine object
		c.setE(e);
		//now pass this objects to persist method
		et.begin();
		em.persist(c);
		em.persist(e);
		et.commit();
	}
}
