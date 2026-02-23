package com.kce.service;

import java.time.LocalDate;

import com.kce.bean.Member;
import com.kce.bean.Membership;
import com.kce.dao.MemberDAO;
import com.kce.dao.MembershipDAO;
import com.kce.util.ValidationException;

public class GymService {

    private MemberDAO memberDAO = new MemberDAO();
    private MembershipDAO membershipDAO = new MembershipDAO();

    public boolean enrollMembership(String memberId,
                                    String type,
                                    LocalDate start,
                                    LocalDate end) throws Exception {

        if (memberId == null || type == null || start == null || end == null || start.isAfter(end)) {
            throw new ValidationException();
        }

        Member member = memberDAO.findMember(memberId);
        if (member == null) {
            return false;
        }

        if (membershipDAO.hasActiveMembership(memberId)) {
            throw new ValidationException();
        }

        Membership membership = new Membership();
        membership.setMemberId(memberId);
        membership.setMembershipType(type);
        membership.setStartDate(start);
        membership.setEndDate(end);
        membership.setStatus("ACTIVE");

        return membershipDAO.recordMembership(membership);
    }

    
    public boolean cancelMembership(String memberId) throws Exception {

        if (memberId == null || memberId.isBlank()) {
            throw new ValidationException();
        }

        return membershipDAO.cancelMembership(memberId);
    }
}