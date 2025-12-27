package com.examly.springapp.service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {
    
    @Autowired
    private MemberRepository memberRepository;
    
    @Override
    public Member getMemberById(Long id) {
        return memberRepository.findById(id).orElse(null);
    }
    
    @Override
    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }
    
    @Override
    public Page<Member> getMembers(Pageable pageable) {
        return memberRepository.findAll(pageable);
    }
    
    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }
}