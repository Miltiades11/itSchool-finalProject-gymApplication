package com.itSchool.finalSpringProject.service.impl;

import com.itSchool.finalSpringProject.entity.GymClass;
import com.itSchool.finalSpringProject.entity.Member;
import com.itSchool.finalSpringProject.entity.Membership;
import com.itSchool.finalSpringProject.enums.MembershipType;
import com.itSchool.finalSpringProject.model.MemberDTO;
import com.itSchool.finalSpringProject.model.MembershipDTO;
import com.itSchool.finalSpringProject.repository.GymClassRepository;
import com.itSchool.finalSpringProject.repository.MemberRepository;
import com.itSchool.finalSpringProject.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final GymClassRepository gymClassRepository;

    @Autowired
    public MemberServiceImpl(MemberRepository memberRepository, GymClassRepository gymClassRepository) {
        this.memberRepository = memberRepository;
        this.gymClassRepository = gymClassRepository;
    }

    @Override
    public MemberDTO getMemberById(long id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() ->  new RuntimeException("Member not found"));
        return convertToMemberDTO(member);
    }

    @Override
    public List<MemberDTO> getAllMembers() {
        return memberRepository.findAll().stream()
                .map(member -> convertToMemberDTO(member))
                .collect(Collectors.toList());
    }

    @Override
    public MemberDTO addMember(MemberDTO memberDTO) {
        Member member = convertToMember(memberDTO);
        Member savedMember = memberRepository.save(member);
        return convertToMemberDTO(savedMember);
    }

    @Override               //PUT
    public MemberDTO updateMember(MemberDTO memberDTO) {
        Member memberToUpdate = memberRepository.findById(memberDTO.getId())
                .orElseThrow(() ->  new RuntimeException("Member not found with id: " +
                     memberDTO.getId()));
        memberToUpdate.setCnp(memberDTO.getCnp());
        memberToUpdate.setFullName(memberDTO.getFullName());
        memberToUpdate.setAge(memberDTO.getAge());
        memberToUpdate.setEmail(memberDTO.getEmail());
        memberToUpdate.setPhoneNumber( memberDTO.getPhoneNumber());
        memberToUpdate.setRegistrationDate(memberDTO.getRegistrationDate());


        if (memberDTO.getMembership() != null && memberDTO.getMembership().getType() != null) {

            MembershipDTO membershipDTO = memberDTO.getMembership();
            if (memberToUpdate.getMembership() == null) {

                memberToUpdate.setMembership(convertToMembership(membershipDTO));
            } else {

                memberToUpdate.getMembership().setType(membershipDTO.getType());
                memberToUpdate.getMembership().setStartDate(membershipDTO.getStartDate());

                memberToUpdate.getMembership().setEndDate(
                        membershipDTO.getStartDate()
                                .plusMonths(membershipDTO.getType() == MembershipType.monthly ? 1 : 12));
            }
        }
        Member updatedMember = memberRepository.save(memberToUpdate);
        return convertToMemberDTO(updatedMember);
    }

    @Override
    public void deleteMember(long id) {
        if(memberRepository.existsById(id)){
            memberRepository.deleteById(id);
        } else{
            throw new RuntimeException("Member not found with id: " + id);
        }
    }

    @Override
    public MemberDTO addClassToMember(Long memberId, Long classId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found by id: " + memberId));

        Membership membership = member.getMembership();

        if (membership == null || !membership.isActive()) {
            throw new RuntimeException("Member does not have an active membership");
        }

        GymClass gymClass = gymClassRepository.findById(classId)
                .orElseThrow(() ->
                        new RuntimeException("Class not found by id: " + classId));

        if (member.getGymClasses().contains(gymClass)) {
            throw new RuntimeException("Member is already enrolled in this class");
        }

        if (gymClass.getMembers().size() >= gymClass.getCapacity()) {
            throw new RuntimeException("Class capacity reached");
        }

        member.getGymClasses().add(gymClass);
        memberRepository.save(member);

        return convertToMemberDTO(member);
    }

    @Override
    public MemberDTO removeClassFromMember(Long memberId, Long classId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() ->
                        new RuntimeException("Member not found by id: " + memberId));

        GymClass gymClass = gymClassRepository.findById(classId)
                .orElseThrow(() ->
                        new RuntimeException("Class not found by id: " + classId));

        if (!member.getGymClasses().contains(gymClass)) {
            throw new RuntimeException("Member is not enrolled in this class");
        }

        member.getGymClasses().remove(gymClass);
        memberRepository.save(member);

        return convertToMemberDTO(member);
    }

    //===========================UTILS===================================

    private MemberDTO convertToMemberDTO(Member member) {

        MemberDTO memberDTO = new MemberDTO( member.getId(),
                member.getCnp(),
                member.getFullName(),
                member.getAge(),
                member.getEmail(),
                member.getPhoneNumber(),
                member.getRegistrationDate(),
                convertToMembershipDTO(member.getMembership()));

        memberDTO.setGymClassIds(member.getGymClasses().stream()
                .map(GymClass::getId)
                .collect(Collectors.toSet()));
        return memberDTO;
    }

    private Member convertToMember(MemberDTO memberDTO){

         Member member =  new Member(memberDTO.getCnp(),memberDTO.getFullName(), memberDTO.getAge(),
                memberDTO.getEmail(), memberDTO.getPhoneNumber(), memberDTO.getRegistrationDate());

        if (memberDTO.getMembership() != null && memberDTO.getMembership().getType() != null) {
            member.setMembership(convertToMembership(memberDTO.getMembership()));
        }
        return member;
    }

    private MembershipDTO convertToMembershipDTO(Membership membership) {
        if (membership == null){
            return null;
        }
        return new MembershipDTO(membership.getId(), membership.getType(), membership.getStartDate(),
                membership.getEndDate()
        );
    }

    private Membership convertToMembership(MembershipDTO membershipDTO) {
        if (membershipDTO == null){
            return null;
        }
        return new Membership(membershipDTO.getType(), membershipDTO.getStartDate());
    }
}