package onetoone.crud;

import java.util.InputMismatchException;
import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import onetoone.model.Car;
import onetoone.model.Engine;

public class TestToUpdateEngine2 {
	public static Scanner s = new Scanner(System.in);

	public static void main(String[] args) {
		try {
			// create EntityManagerFactory
			EntityManagerFactory emf = Persistence.createEntityManagerFactory("ritesh");
			// create EntityMnager to perform CRUD
			EntityManager em = emf.createEntityManager();
			// create EntityTransaction object
			EntityTransaction et = em.getTransaction();
			System.out.println("User enter car id");
			Engine e = em.find(Car.class, s.nextInt()).getE();
			System.out.println("User enter new HP for this engine");
			e.setHp(s.nextDouble());
			et.begin();
			em.merge(e);
			et.commit();
		} catch (NullPointerException | InputMismatchException e) {
			// TODO: handle exception
			if(e instanceof NullPointerException) 
				System.out.println("User entered valid car id");
			else
				System.out.println("user enter proper input");
		}
	}
}
