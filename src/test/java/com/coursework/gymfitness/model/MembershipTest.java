package com.coursework.gymfitness.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MembershipTest {

    @Test
    void testBasicMembershipBenefits() {

        Membership membership = new BasicMembership("Basic",3000);

        String actual = membership.membershipBenefits();
        assertEquals("Standard gym aceess",actual);
    }

    @Test
    void testStudentMembershipBenefits() {

        Membership membership1 = new StudentMembership("Student",1000);

        String actual = membership1.membershipBenefits();
        assertEquals("Gym access at a student rate",actual);
    }

    @Test
    void testPremiumMembershipBenefits() {

        Membership membership2 = new PremiumMembership("Premium",5000);

        String actual = membership2.membershipBenefits();
        assertEquals("Gym access and personal training",actual);
    }

}
