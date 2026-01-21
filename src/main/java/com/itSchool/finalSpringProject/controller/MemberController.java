package com.itSchool.finalSpringProject.controller;


import com.itSchool.finalSpringProject.model.MemberDTO;
import com.itSchool.finalSpringProject.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    @Autowired
    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("{id}")
    public MemberDTO getMemberById(@PathVariable long id){
        return memberService.getMemberById(id);
    }

    @GetMapping
    public List<MemberDTO> getAllMembers(){
        return memberService.getAllMembers();
    }

    @PostMapping
    public MemberDTO addMember(@RequestBody MemberDTO memberDTO){
        return memberService.addMember(memberDTO);
    }

    @PutMapping
    public MemberDTO updateMember(@RequestBody MemberDTO memberDTO){
        return memberService.updateMember(memberDTO);
    }

    @DeleteMapping("{id}")
    public void deleteMember(@PathVariable long id){
        memberService.deleteMember(id);
    }

    @PatchMapping("{memberId}/classes/{classId}")
    public MemberDTO addClassToMember(@PathVariable Long memberId, @PathVariable Long classId){
        return memberService.addClassToMember(memberId, classId);
    }

    @DeleteMapping("{memberId}/classes/{classId}")
    public MemberDTO deleteClassFromMember(@PathVariable Long memberId, @PathVariable Long classId){
        return memberService.removeClassFromMember(memberId, classId);
    }
}
