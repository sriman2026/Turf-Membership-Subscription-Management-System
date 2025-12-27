package com.examly.springapp.controller;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.service.MembershipTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {
    
    @Autowired
    private MembershipTypeService membershipTypeService;
    
    @GetMapping("/{id}")
    public ResponseEntity<MembershipType> getMembershipType(@PathVariable Long id) {
        MembershipType membershipType = membershipTypeService.getMembershipTypeById(id);
        return ResponseEntity.ok(membershipType);
    }
    
    @PostMapping
    public ResponseEntity<MembershipType> createMembershipType(@RequestBody MembershipType membershipType) {
        MembershipType saved = membershipTypeService.saveMembershipType(membershipType);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MembershipType> updateMembershipType(@PathVariable Long id, @RequestBody MembershipType membershipType) {
        membershipType.setTypeId(id);
        MembershipType updated = membershipTypeService.saveMembershipType(membershipType);
        return ResponseEntity.ok(updated);
    }
    
    @GetMapping
    public ResponseEntity<List<MembershipType>> getAllMembershipTypes() {
        List<MembershipType> types = membershipTypeService.getAllMembershipTypes();
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/name/{typeName}")
    public ResponseEntity<?> getMembershipTypesByName(@PathVariable String typeName) {
        List<MembershipType> types = membershipTypeService.getMembershipTypesByName(typeName);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/price")
    public ResponseEntity<List<MembershipType>> getMembershipTypesByPriceRange(@RequestParam Double min, @RequestParam Double max) {
        List<MembershipType> types = membershipTypeService.getMembershipTypesByPriceRange(min, max);
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/duration-greater/{months}")
    public ResponseEntity<?> getMembershipTypesByDurationGreaterThan(@PathVariable Integer months) {
        List<MembershipType> types = membershipTypeService.getMembershipTypesByDurationGreaterThan(months);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found with duration greater than " + months);
        }
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/price-less/{price}")
    public ResponseEntity<?> getMembershipTypesByPriceLessThan(@PathVariable Double price) {
        List<MembershipType> types = membershipTypeService.getMembershipTypesByPriceLessThan(price);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }
}