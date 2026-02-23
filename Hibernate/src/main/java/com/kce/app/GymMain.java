package com.kce.app;

import java.time.LocalDate;

import com.kce.bean.Member;
import com.kce.dao.MemberDAO;
import com.kce.service.GymService;

public class GymMain {

    public static void main(String[] args) {

        GymService gymService = new GymService();
        
        System.out.println("--- Gym Membership Console ---");
        MemberDAO memberDAO = new MemberDAO();

        Member member = new Member();
        member.setMemberId("M005");
        member.setFullName("Abi");
        member.setPhone("7862310641");
        member.setEmail("Abi@gmail.com");
        member.setStatus("ACTIVE");

        boolean memberInserted = memberDAO.insertMember(member);
        System.out.println(memberInserted ? "MEMBER ADDED" : "MEMBER FAILED");
        boolean result;

        try {
            result = gymService.enrollMembership(
                    "M005",
                    "MONTHLY",
                    LocalDate.now(),
                    LocalDate.now().plusMonths(1)
            );
            System.out.println(result ? "ENROLLED" : "FAILED");
        } catch (Exception e) {
            System.out.println("Enrollment Error: " + e);
        }

      
        try {
            result = gymService.cancelMembership("M004");
            System.out.println(result ? "CANCELLED" : "FAILED");
        } catch (Exception e) {
            System.out.println("Cancellation Error: " + e);
        }
    }
}