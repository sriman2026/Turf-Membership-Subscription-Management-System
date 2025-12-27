package com.examly.springapp.service;

import com.examly.springapp.model.Membership;
import com.examly.springapp.repository.MembershipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MembershipServiceImpl implements MembershipService {
    
    @Autowired
    private MembershipRepository membershipRepository;
    
    @Override
    public Membership getMembershipById(Long id) {
        return membershipRepository.findById(id).orElse(null);
    }
    
    @Override
    public Membership saveMembership(Membership membership) {
        return membershipRepository.save(membership);
    }
    
    @Override
    public List<Membership> getAllMemberships() {
        return membershipRepository.findAll();
    }
    
    @Override
    public Membership updateMembership(Membership membership) {
        return membershipRepository.save(membership);
    }
}