package edu.jpa.service;

import edu.jpa.entity.Company;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class CompanyService {
    private static EntityManagerFactory emf = null;
    static {
        init();
    }

    public Company getCompany(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            Company company = em.find(Company.class, id);
            if (company == null) {
                em.getTransaction().begin();
                company = new Company();
                company.setName("New Company");
                em.persist(company);
                em.getTransaction().commit();
            }
            return company;
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw ex;
        } finally {
            em.close();
        }
    }

    public void saveCompany(Company company) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            if (!em.contains(company)) {
                company = em.merge(company);
            }
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw ex;
        } finally {
            em.close();
        }
    }

    private static void init() {
        emf = Persistence.createEntityManagerFactory("persistenceUnits.lab05");
    }
}
