package com.coursework.gymfitness.service;

import com.coursework.gymfitness.repository.MemberRepository;
import com.coursework.gymfitness.repository.ClassBookingRepository;
import com.coursework.gymfitness.model.Member;
import com.coursework.gymfitness.model.BasicMembership;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import com.coursework.gymfitness.exception.ResourceNotFoundException;
import java.util.List;
import com.coursework.gymfitness.exception.ConflictException;
import com.coursework.gymfitness.exception.BadRequestException;
import com.coursework.gymfitness.model.ClassBooking;
import com.coursework.gymfitness.model.FitnessClass;
import com.coursework.gymfitness.model.Trainer;
import com.coursework.gymfitness.model.BookingStatus;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;



@ExtendWith(MockitoExtension.class)
public class MemberServiceTest {

    //Creates a simulated repository
    @Mock
    private MemberRepository memberRepository;

    @Mock
    private ClassBookingRepository classBookingRepository;

    @InjectMocks
    private MemberService memberService;


    @Test
    void testGetMemberById() {

        Member member = new Member(1L,"Alex","alex@example.com",new BasicMembership("Basic",3000));
        when(memberRepository.findById(1L))
                .thenReturn(Optional.of(member));

        Member result = memberService.getMemberById(1L);

        assertEquals(member,result);
    }

    @Test
    void testGetMissingMember() {

        when(memberRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> memberService.getMemberById(99L));
    }

    @Test
    void testGetAllMembers() {

        Member member1 = new Member(1L, "Alex", "alex@example.com", new BasicMembership("Basic", 3000));
        Member member2 = new Member(2L, "David", "david@example.com", new BasicMembership("Basic", 3000));

        when(memberRepository.findAll())
                .thenReturn(List.of(member1, member2));

        List<Member> result = memberService.getAllMembers();

        assertEquals(2, result.size());
    }

    @Test
    void testCreateMember() {

        Member member = new Member(6L, "David", "david@example.com", new BasicMembership("Basic", 3000));

        when(memberRepository.findById(6L))
                .thenReturn(Optional.empty());

        when(memberRepository.save(member))
                .thenReturn(member);

        Member result = memberService.createMember(member);

        assertEquals(member, result);

        verify(memberRepository).save(member);
    }

    @Test
    void testCreateDuplicateMember() {

        Member member = new Member(1L, "Alex", "alex@example.com", new BasicMembership("Basic", 3000));

        when(memberRepository.findById(1L))
                .thenReturn(Optional.of(member));

        assertThrows(ConflictException.class,
                () -> memberService.createMember(member));

        verify(memberRepository, never()).save(any(Member.class));
    }

    @Test
    void testCreateMemberWithEmptyName() {

        Member member = new Member(6L, "", "david@example.com", new BasicMembership("Basic", 3000));

        assertThrows(BadRequestException.class,
                () -> memberService.createMember(member));

        verify(memberRepository, never()).save(any(Member.class));
    }

    @Test
    void testUpdatingMember() {

        Member existingMember = new Member(1L, "Alex", "alex@example.com", new BasicMembership("Basic", 3000));
        Member updatedMember = new Member(  99L, "Alexander", "alexander@example.com", new BasicMembership("Basic", 3000));

        when(memberRepository.findById(1L))
                .thenReturn(Optional.of(existingMember));

        when(memberRepository.save(existingMember))
                .thenReturn(existingMember);

        Member result = memberService.updateMember(1L, updatedMember);

        assertEquals("Alexander",result.getName());
        assertEquals("alexander@example.com",result.getEmail());
        assertEquals(1L,result.getId());
    }

    @Test
    void testDeleteMember() {

        Member member = new Member(1L, "Alex", "alex@example.com", new BasicMembership("Basic", 3000));

        when(memberRepository.findById(1L))
                .thenReturn(Optional.of(member));

        when(classBookingRepository.findAll())
                .thenReturn(List.of());

        memberService.deleteMember(1L);

        verify(memberRepository).deleteById(1L);
    }

    @Test
    void testDeleteMemberWithExistingBookings() {

        Member member = new Member(1L, "Alex", "alex@example.com", new BasicMembership("Basic", 3000));
        Trainer trainer = new Trainer(1L, "David", "david@example.com", "Yoga");
        FitnessClass fitnessClass = new FitnessClass(1L, "Yoga", 20, LocalDateTime.now().plusDays(1), trainer);
        ClassBooking booking = new ClassBooking(1L, member, fitnessClass, LocalDateTime.now(), 0.0, BookingStatus.BOOKED);

        when(memberRepository.findById(1L))
                .thenReturn(Optional.of(member));

        when(classBookingRepository.findAll())
                .thenReturn(List.of(booking));

        assertThrows(ConflictException.class,
                () -> memberService.deleteMember(1L));
        // Ensures invalid changes are never saved to the repository.
        verify(memberRepository, never()).deleteById(1L);
    }



}

