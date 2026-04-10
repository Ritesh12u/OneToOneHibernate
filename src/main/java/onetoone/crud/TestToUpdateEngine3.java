package onetoone.crud;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class TestToUpdateEngine3 {
	// SQL-> Update engine set value where engine_id = (select engine_id from Car
	// where model_no =1)
	public static void main(String[] args) {
		// create EntityManagerFactory
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("ritesh");
		// create EntityMnager to perform CRUD
		EntityManager em = emf.createEntityManager();
		// create EntityTransaction object
		EntityTransaction et = em.getTransaction();
		String jpql = "Update Engine en set en.hp=:newHp where en.engineId="
				+ "(select c.e.engineId from Car c where c.modelNo=:modelno)";
		//create Query object -> to execute jpql Query
		Query q = em.createQuery(jpql);
		//set The actual data in the query
		System.out.println("user enter new hp");
		q.setParameter("newHp", TestToUpdateEngine2.s.nextDouble());
		System.out.println("User enter car model number");
		q.setParameter("modelno", TestToUpdateEngine2.s.nextInt());
		//Execute jpql query
		et.begin();
		q.executeUpdate();
		et.commit();
	}
}
