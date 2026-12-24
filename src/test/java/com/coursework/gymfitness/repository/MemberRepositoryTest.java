package com.coursework.gymfitness.repository;

import com.coursework.gymfitness.model.Member;
import com.coursework.gymfitness.model.BasicMembership;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MemberRepositoryTest {


    @Test
        void testSaveMember() {

            MemberRepository repository = new InMemoryMemberRepository();

            Member member = new Member(
                    1L, "Alex", "alex@example.com",
                    new BasicMembership("Basic", 3000)
            );

            Member savedMember = repository.save(member);

            assertEquals(member, savedMember);
            assertEquals(member, repository.findById(1L).orElseThrow());
        }

}
