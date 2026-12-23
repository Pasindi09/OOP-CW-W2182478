package com.coursework.gymfitness.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static com.coursework.gymfitness.model.BookingStatus.BOOKED;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClassBookingTest {

    @Test
    void testClassBookingDetails() {

        LocalDateTime startTime = LocalDateTime.of(2026, 12, 28, 10, 30);
        LocalDateTime bookingTime = LocalDateTime.of(2026, 12, 23, 9, 0);

        Membership membership = new BasicMembership("Basic",3000);
        Member member = new Member (1L,"Alex","alex@example.com",membership);
        Trainer trainer = new Trainer (1L,"David","david@example.com","Yoga");
        FitnessClass fitnessClass = new FitnessClass (1L,"Yoga",20,startTime,trainer);
        ClassBooking classBooking = new ClassBooking(1L,member,fitnessClass,bookingTime,0.0,BOOKED);

        assertEquals(member,classBooking.getMember());
        assertEquals(1L,classBooking.getId());
        assertEquals(fitnessClass,classBooking.getFitnessClass());
        assertEquals(bookingTime,classBooking.getBookingTime());
        assertEquals(BOOKED,classBooking.getStatus());



    }

}
