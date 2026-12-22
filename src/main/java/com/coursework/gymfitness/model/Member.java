package com.coursework.gymfitness.model;

public class Member {
    private Long id;
    private String name;
    private String email;
    private Membership membership;

    public Member(){
    }

    public Member(Long id, String name, String email, Membership membership) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.membership = membership;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }
}
