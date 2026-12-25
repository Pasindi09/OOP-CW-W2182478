package com.coursework.gymfitness.repository;

import com.coursework.gymfitness.model.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ClassBookingRepositoryTest {

    @Test
    void testSaveBooking(){
        ClassBookingRepository repository = new InMemoryClassBookingRepository();

        Membership membership = new BasicMembership("Basic", 3000);
        Member member = new Member(1L, "Alex", "alex@example.com", membership);

        Trainer trainer = new Trainer(1L, "David", "david@example.com", "Yoga");
        LocalDateTime startTime = LocalDateTime.of(2026, 12, 28, 10, 30);
        FitnessClass fitnessClass = new FitnessClass(1L,"Yoga",20,startTime,trainer);

        LocalDateTime bookingTime = LocalDateTime.of(2026, 12, 25, 9, 0);
        ClassBooking classBooking = new ClassBooking(1L,member,fitnessClass,bookingTime,0.0,BookingStatus.BOOKED);

        ClassBooking savedClassBooking = repository.save(classBooking);
        assertEquals(classBooking, savedClassBooking);
        assertEquals(classBooking, repository.findById(1L).orElseThrow());
    }

    @Test
    void testFindMissingBooking(){
        ClassBookingRepository repository = new InMemoryClassBookingRepository();
        assertTrue(repository.findById(99L).isEmpty());
    }

    @Test
    void testFindAllBookings(){
        ClassBookingRepository repository = new InMemoryClassBookingRepository();

        Membership membership = new BasicMembership("Basic", 3000);
        Member member1 = new Member(1L, "Alex", "alex@example.com", membership);
        Member member2 = new Member(2L, "David", "david@example.com",membership);

        Trainer trainer = new Trainer(1L, "David", "david@example.com", "Yoga");
        LocalDateTime startTime = LocalDateTime.of(2026, 12, 28, 10, 30);
        FitnessClass fitnessClass1 = new FitnessClass(1L,"Yoga",20,startTime,trainer);
        FitnessClass fitnessClass2 = new FitnessClass(2L,"Yoga",20,startTime,trainer);

        LocalDateTime bookingTime = LocalDateTime.of(2026, 12, 25, 9, 0);
        ClassBooking classBooking1 = new ClassBooking(1L,member1,fitnessClass1,bookingTime,0.0,BookingStatus.BOOKED);
        ClassBooking classBooking2 = new ClassBooking(3L,member2,fitnessClass2,bookingTime,0.0,BookingStatus.BOOKED);

        repository.save(classBooking1);
        repository.save(classBooking2);

        assertEquals(2, repository.findAll().size());
    }

    @Test
    void testUpdateBooking(){
        ClassBookingRepository repository = new InMemoryClassBookingRepository();

        Membership membership = new BasicMembership("Basic", 3000);
        Member member = new Member(1L, "Alex", "alex@example.com", membership);

        Trainer trainer = new Trainer(1L, "David", "david@example.com", "Yoga");
        LocalDateTime startTime = LocalDateTime.of(2026, 12, 28, 10, 30);
        FitnessClass fitnessClass = new FitnessClass(1L,"Yoga",20,startTime,trainer);

        LocalDateTime bookingTime = LocalDateTime.of(2026, 12, 25, 9, 0);
        ClassBooking classBooking = new ClassBooking(1L,member,fitnessClass,bookingTime,0.0,BookingStatus.BOOKED);
        ClassBooking updatedBooking = new ClassBooking(1L,member,fitnessClass,bookingTime,0.0,BookingStatus.CANCELLED);

        repository.save(classBooking);
        repository.save(updatedBooking);

        assertEquals(BookingStatus.CANCELLED, repository.findById(1L).orElseThrow().getStatus());
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void testDeleteBooking(){
        ClassBookingRepository repository = new InMemoryClassBookingRepository();

        Membership membership = new BasicMembership("Basic", 3000);
        Member member = new Member(1L, "Alex", "alex@example.com", membership);

        Trainer trainer = new Trainer(1L, "David", "david@example.com", "Yoga");
        LocalDateTime startTime = LocalDateTime.of(2026, 12, 28, 10, 30);
        FitnessClass fitnessClass = new FitnessClass(1L,"Yoga",20,startTime,trainer);

        LocalDateTime bookingTime = LocalDateTime.of(2026, 12, 25, 9, 0);
        ClassBooking classBooking = new ClassBooking(1L,member,fitnessClass,bookingTime,0.0,BookingStatus.BOOKED);

        repository.save(classBooking);
        repository.deleteById(1L);

        assertTrue(repository.findById(1L).isEmpty());
        assertEquals(0, repository.findAll().size());
    }


}
