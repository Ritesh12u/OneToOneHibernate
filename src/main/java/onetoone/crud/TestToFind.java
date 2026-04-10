package onetoone.crud;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import onetoone.model.Car;

//task to find one car object and its associated Engine Object 
public class TestToFind {
	public static void main(String[] args) {
		// create EntityManagerFactory
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("ritesh");
		// create EntityMnager to perform CRUD
		EntityManager em = emf.createEntityManager();
		Car c = em.find(Car.class, 1);
		System.out.println(c);
		System.out.println(c.getE());
	}
}
