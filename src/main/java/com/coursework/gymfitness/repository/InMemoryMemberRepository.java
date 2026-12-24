package com.coursework.gymfitness.repository;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Optional;
import java.util.ArrayList;

import com.coursework.gymfitness.model.Member;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryMemberRepository implements MemberRepository  {

    private final Map <Long,Member> members = new HashMap<>();

    @Override
    public Member save(Member entity) {
        //Store the member in the Hashmap
        members.put(entity.getId(), entity);
        //Return the saved member
        return entity;
    }

    @Override
    public Optional<Member> findById(Long id) {
        return Optional.ofNullable(members.get(id));
    }

    @Override
    public List<Member> findAll() {
        return new ArrayList<>(members.values());
    }

    @Override
    public void deleteById(Long id) {
        members.remove(id);

    }


}
