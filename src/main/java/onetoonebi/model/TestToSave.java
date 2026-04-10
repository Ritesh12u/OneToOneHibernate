package onetoonebi.model;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class TestToSave {
	public static void main(String[] args) {
		// create EntityManagerFactory
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("ritesh");
		// create EntityMnager to perform CRUD
		EntityManager em = emf.createEntityManager();
		// create EntityTransaction object
		EntityTransaction et = em.getTransaction();
		Aadhar a = new Aadhar(6969696969l);
		Person p = new Person(6666699999l,"Rahul","Bosti");
		//From Aadhar side and from Person side we need to establish the relationship
		a.setP(p);
		p.setA(a);
		//Begin the transaction, persist object and commit transaction
		et.begin();
		em.persist(p);
		em.persist(a);
		et.commit();
	}
}
