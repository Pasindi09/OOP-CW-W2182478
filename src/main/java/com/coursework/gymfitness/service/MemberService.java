package com.coursework.gymfitness.service;

import org.springframework.stereotype.Service;
import com.coursework.gymfitness.repository.MemberRepository;
import com.coursework.gymfitness.model.Member;
import java.util.List;
import com.coursework.gymfitness.exception.ResourceNotFoundException;
import com.coursework.gymfitness.exception.BadRequestException;
import com.coursework.gymfitness.exception.ConflictException;
import com.coursework.gymfitness.repository.ClassBookingRepository;
import com.coursework.gymfitness.model.ClassBooking;

@Service
public class MemberService {

    private final MemberRepository memberRepository;
    private final ClassBookingRepository classBookingRepository;

    public MemberService(MemberRepository memberRepository,ClassBookingRepository classBookingRepository) {
        this.memberRepository = memberRepository;
        this.classBookingRepository = classBookingRepository;
    }

    private void validateMember(Member member) {

        if (member == null) {
            throw new BadRequestException("Member is required");
        }

        if (member.getName() == null || member.getName().isBlank()) {
            throw new BadRequestException("Member name is required");
        }

        if (member.getEmail() == null || member.getEmail().isBlank()
                || !member.getEmail().contains("@")) {
            throw new BadRequestException("Invalid email address");
        }

        if (member.getMembership() == null) {
            throw new BadRequestException("Membership is required");
        }
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public Member getMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Member not found with ID: " + id));

    }

    public Member createMember(Member member) {

        validateMember(member);


        if (member.getId() == null || member.getId() <= 0) {
            throw new BadRequestException("Invalid member ID");
        }

        if (memberRepository.findById(member.getId()).isPresent()) {
            throw new ConflictException("Member ID already exists");
        }

        return memberRepository.save(member);
    }

    public Member updateMember(Long id, Member member) {

        Member existingMember = getMemberById(id);
        validateMember(member);
        existingMember.setName(member.getName());
        existingMember.setEmail(member.getEmail());
        existingMember.setMembership(member.getMembership());

        return memberRepository.save(existingMember);
    }

    public void deleteMember(Long id) {

        getMemberById(id);

        for (ClassBooking booking : classBookingRepository.findAll()) {

            if (booking.getMember().getId().equals(id)) {
                throw new ConflictException("Cannot delete member with existing booking");
            }
        }

        memberRepository.deleteById(id);
    }



}