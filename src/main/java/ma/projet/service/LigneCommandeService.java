package ma.projet.service;

import ma.projet.classes.LigneCommandeProduit;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class LigneCommandeProduitService
        implements IDao<LigneCommandeProduit> {

    @Override
    public boolean create(LigneCommandeProduit o) {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        session.persist(o);

        tx.commit();
        session.close();

        return true;
    }

    @Override
    public boolean delete(LigneCommandeProduit o) {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        session.remove(o);

        tx.commit();
        session.close();

        return true;
    }

    @Override
    public boolean update(LigneCommandeProduit o) {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        session.merge(o);

        tx.commit();
        session.close();

        return true;
    }

    @Override
    public LigneCommandeProduit findById(int id) {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        LigneCommandeProduit l =
                session.get(LigneCommandeProduit.class, id);

        session.close();

        return l;
    }

    @Override
    public List<LigneCommandeProduit> findAll() {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        List<LigneCommandeProduit> lignes =
                session.createQuery(
                                "from LigneCommandeProduit",
                                LigneCommandeProduit.class)
                        .getResultList();

        session.close();

        return lignes;
    }
}