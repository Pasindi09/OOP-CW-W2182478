package com.coursework.gymfitness.model;

public class Member {
    private Long id;
    private String name;
    private String email;
    private Membership membership;

    public Member(){
    }

    public Member(Long id,String name,String email,Membership membership) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.membership = membership;
    }
}
