package com.kce.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.kce.bean.Membership;
import com.kce.util.HibernateUtil;

public class MembershipDAO {

    public boolean recordMembership(Membership membership) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(membership);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
        return false;
    }

    // ✅ FIXED METHOD
    public boolean cancelMembership(String memberId) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            Query<Membership> query = session.createQuery(
                "FROM Membership m WHERE m.memberId = :mid AND m.status = 'ACTIVE'",
                Membership.class
            );

            query.setParameter("mid", memberId);

            Membership membership = query.uniqueResult();

            if (membership != null) {
                membership.setStatus("CANCELLED");
                tx.commit();   // Dirty checking will update automatically
                return true;
            }

            return false;

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
        return false;
    }

    // ✅ FIXED HQL
    public boolean hasActiveMembership(String memberId) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Query<Long> query = session.createQuery(
                "SELECT COUNT(m) FROM Membership m WHERE m.memberId = :mid AND m.status = 'ACTIVE'",
                Long.class
            );

            query.setParameter("mid", memberId);

            return query.uniqueResult() > 0;
        }
    }

    // ✅ FIXED HQL
    public int getActiveMembershipCount(String membershipType) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Query<Long> query = session.createQuery(
                "SELECT COUNT(m) FROM Membership m WHERE m.membershipType = :type AND m.status = 'ACTIVE'",
                Long.class
            );

            query.setParameter("type", membershipType);

            return query.uniqueResult().intValue();
        }
    }
}