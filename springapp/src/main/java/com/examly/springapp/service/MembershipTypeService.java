package com.examly.springapp.service;

import com.examly.springapp.model.MembershipType;
import java.util.List;

public interface MembershipTypeService {
    MembershipType getMembershipTypeById(Long id);
    MembershipType saveMembershipType(MembershipType membershipType);
    List<MembershipType> getAllMembershipTypes();
    List<MembershipType> getMembershipTypesByName(String typeName);
    List<MembershipType> getMembershipTypesByPriceRange(Double min, Double max);
    List<MembershipType> getMembershipTypesByDurationGreaterThan(Integer months);
    List<MembershipType> getMembershipTypesByPriceLessThan(Double price);
}