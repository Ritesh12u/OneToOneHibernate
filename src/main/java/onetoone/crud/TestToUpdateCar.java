package onetoone.crud;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import onetoone.model.Car;
import onetoone.model.Engine;

public class TestToUpdateCar {
	public static void main(String[] args) {
		// create EntityManagerFactory
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("ritesh");
		// create EntityMnager to perform CRUD
		EntityManager em = emf.createEntityManager();
		// create EntityTransaction object
		EntityTransaction et = em.getTransaction();
		//Find car object with the primary key 1
		Car c = em.find(Car.class, 1);
		//set engine object to the car
		c.setE(em.find(Engine.class, 101));
		//Update the car record in DB by using merge method
		et.begin();
		em.merge(c);
		et.commit();
	}
}
