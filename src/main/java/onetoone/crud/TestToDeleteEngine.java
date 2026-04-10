package onetoone.crud;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import onetoone.model.Car;
import onetoone.model.Engine;

//Target -> To delete Engine with id 102
//since Engine id 102 is still referenced from Car Table, Before removing Engine record
//remove the connection from Car table
public class TestToDeleteEngine {
	public static void main(String[] args) {
		// create EntityManagerFactory
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("ritesh");
		// create EntityMnager to perform CRUD
		EntityManager em = emf.createEntityManager();
		// create EntityTransaction object
		EntityTransaction et = em.getTransaction();
		Engine e = em.find(Engine.class,102);
		Car c = em.find(Car.class, 2);
		c.setE(null);
		et.begin();
		em.merge(c);
		em.remove(e);
		et.commit();
	}
}
