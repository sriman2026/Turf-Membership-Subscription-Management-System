package com.examly.springapp.service;

import com.examly.springapp.model.Member;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface MemberService {
    Member getMemberById(Long id);
    Member saveMember(Member member);
    Page<Member> getMembers(Pageable pageable);
    List<Member> getAllMembers();
}