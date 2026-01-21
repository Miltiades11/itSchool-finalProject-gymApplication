package com.itSchool.finalSpringProject.service;

import com.itSchool.finalSpringProject.model.MemberDTO;

import java.util.List;

public interface MemberService {

    MemberDTO getMemberById(long id);

    List<MemberDTO> getAllMembers();

    MemberDTO addMember(MemberDTO memberDTO);

    MemberDTO updateMember(MemberDTO memberDTO); // PUT

    void deleteMember(long id);

    MemberDTO addClassToMember(Long memberId, Long classId);

    MemberDTO removeClassFromMember(Long memberId, Long classId);

}
