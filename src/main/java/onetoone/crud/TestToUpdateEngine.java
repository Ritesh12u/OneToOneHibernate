package onetoone.crud;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import onetoone.model.Engine;

//Target -> We need to engine with id 101 then update the HP to 110
public class TestToUpdateEngine {
	public static void main(String[] args) {
		// create EntityManagerFactory
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("ritesh");
		// create EntityMnager to perform CRUD
		EntityManager em = emf.createEntityManager();
		// create EntityTransaction object
		EntityTransaction et = em.getTransaction();
		Engine e = em.find(Engine.class, 101);
		//set the HP 
		e.setHp(110);
		et.begin();
		em.merge(e);
		et.commit();
	}
}
