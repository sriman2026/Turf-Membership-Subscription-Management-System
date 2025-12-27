package com.examly.springapp.service;

import com.examly.springapp.model.Membership;
import java.util.List;

public interface MembershipService {
    Membership getMembershipById(Long id);
    Membership saveMembership(Membership membership);
    List<Membership> getAllMemberships();
    Membership updateMembership(Membership membership);
}