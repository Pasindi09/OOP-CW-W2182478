package com.coursework.gymfitness.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MemberTest {

    @Test
    void testMemberDetails() {

        Membership membership = new BasicMembership("Basic", 3000);

        Member member = new Member(1L, "Alex", "alex@example.com", membership);
        assertEquals("Alex", member.getName());
        assertEquals(1L,member.getId());
        assertEquals("alex@example.com",member.getEmail());
        assertEquals(membership,member.getMembership());

    }
}
