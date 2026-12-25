package com.coursework.gymfitness.repository;

import com.coursework.gymfitness.model.Member;
import com.coursework.gymfitness.model.BasicMembership;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MemberRepositoryTest {


    @Test
    void testSaveMember() {
        MemberRepository repository = new InMemoryMemberRepository(); //Stores and manages member objects
        Member member = new Member(1L, "Alex", "alex@example.com", new BasicMembership("Basic", 3000)); //	Holds one member's information

        Member savedMember = repository.save(member);
        assertEquals(member, savedMember);
        assertEquals(member, repository.findById(1L).orElseThrow());
    }

    @Test
    void testFindMissingMember(){
        MemberRepository repository = new InMemoryMemberRepository();

        assertTrue(repository.findById(99L).isEmpty());
    }

    @Test
    void testFindAllMembers(){
        MemberRepository repository = new InMemoryMemberRepository();
        Member member1 = new Member(5L, "Alex", "alex@example.com", new BasicMembership("Basic", 3000));
        Member member2 = new Member(6L, "Alex", "alex@example.com", new BasicMembership("Basic", 3000));

        repository.save(member1);
        repository.save(member2);

        assertEquals(2, repository.findAll().size());
    }

    @Test
    void testUpdateMember(){
        MemberRepository repository = new InMemoryMemberRepository();
        Member member1 = new Member(1L, "Alex", "alex@example.com", new BasicMembership("Basic", 3000));
        Member member2 = new Member(1L, "David", "david@example.com", new BasicMembership("Basic", 3000));

        repository.save(member1);
        repository.save(member2);

        assertEquals("David", repository.findById(1L).orElseThrow().getName());
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void testDeleteMember(){
        MemberRepository repository = new InMemoryMemberRepository();
        Member member1 = new Member(1L, "Alex", "alex@example.com", new BasicMembership("Basic", 3000));

        repository.save(member1);
        repository.deleteById(1L);

        assertTrue(repository.findById(1L).isEmpty());
        assertEquals(0, repository.findAll().size());
    }

}
