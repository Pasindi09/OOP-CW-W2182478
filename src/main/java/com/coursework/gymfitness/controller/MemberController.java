package com.coursework.gymfitness.controller;

import com.coursework.gymfitness.model.Member;
import com.coursework.gymfitness.model.ClassBooking;
import com.coursework.gymfitness.service.MemberService;
import com.coursework.gymfitness.service.ClassBookingService;

import io.swagger.v3.oas.annotations.Operation;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;
    private final ClassBookingService classBookingService;

    public MemberController(MemberService memberService,
                            ClassBookingService classBookingService) {

        this.memberService = memberService;
        this.classBookingService = classBookingService;
    }

    @Operation(summary = "Retrieve all members")
    @GetMapping
    public List<Member> getAllMembers() {
        return memberService.getAllMembers();
    }

    @Operation(summary = "Retrieve a member by ID")
    @GetMapping("/{id}")
    public Member getMemberById(@PathVariable("id") Long id) {
        return memberService.getMemberById(id);
    }

    // Returns HTTP 201 when a new member is successfully created.
    @Operation(summary = "Create a new member")
    @PostMapping
    public ResponseEntity<Member> createMember(@RequestBody Member member) {

        Member createdMember = memberService.createMember(member);

        return new ResponseEntity<>(createdMember, HttpStatus.CREATED);
    }

    @Operation(summary = "Update an existing member")
    @PutMapping("/{id}")
    public Member updateMember(@PathVariable("id") Long id,
                               @RequestBody Member member) {

        return memberService.updateMember(id, member);
    }

    // Returns HTTP 204 after successful deletion.
    @Operation(summary = "Delete a member")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable("id") Long id) {

        memberService.deleteMember(id);

        return ResponseEntity.noContent().build();
    }

    // Exposes the one-to-many relationship between members and bookings.
    @Operation(summary = "Retrieve member booking history")
    @GetMapping("/{id}/bookings")
    public List<ClassBooking> getMemberBookingHistory(
            @PathVariable("id") Long id) {

        return classBookingService.getMemberBookingHistory(id);
    }
}