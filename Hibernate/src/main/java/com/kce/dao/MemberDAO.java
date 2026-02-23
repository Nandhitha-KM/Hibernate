package com.kce.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.kce.bean.Member;
import com.kce.util.HibernateUtil;

public class MemberDAO {

    
	public Member findMember(String memberId) {
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    	Member member=session.get(Member.class, memberId);
	    	session.close();
	    	return member;
	}

  
    public List<Member> viewAllMembers() {
    	try(Session session = HibernateUtil.getSessionFactory().openSession()){
    		return session.createQuery("FROM MEMBER_TABLE", Member.class).list();
    	}
    }

   
    public boolean insertMember(Member member) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(member);
            transaction.commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    
    public boolean deleteMember(int memberId) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Member member = session.get(Member.class, memberId);
            if (member != null) {
                session.delete(member);
                transaction.commit();
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}