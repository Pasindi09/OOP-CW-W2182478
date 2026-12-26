package com.coursework.gymfitness.config;

import com.coursework.gymfitness.repository.MemberRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.coursework.gymfitness.model.Member;
import com.coursework.gymfitness.model.BasicMembership;
import com.coursework.gymfitness.model.PremiumMembership;
import com.coursework.gymfitness.model.StudentMembership;

@Component
public class DataInitializer implements CommandLineRunner {

    private final MemberRepository memberRepository;

    public DataInitializer(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        Member member1 = new Member(1L,"Alex","alex@example.com",new BasicMembership("Basic",3000));
        Member member2 = new Member(2L,"Sarah","sarah@example.com",new PremiumMembership("Premium",5000));
        Member member3 = new Member(3L,"Daniel","daniel@example.com",new StudentMembership("Student",2000));
        Member member4 = new Member(4L,"Emma","emma@example.com",new BasicMembership("Basic",3000));
        Member member5 = new Member(5L,"James","james@example.com",new PremiumMembership("Premium",5000));

        memberRepository.save(member1);
        memberRepository.save(member2);
        memberRepository.save(member3);
        memberRepository.save(member4);
        memberRepository.save(member5);

        System.out.println("Members loaded: " + memberRepository.findAll().size());
    }


}
