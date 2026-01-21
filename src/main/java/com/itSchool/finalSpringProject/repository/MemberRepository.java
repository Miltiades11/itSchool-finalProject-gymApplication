package com.itSchool.finalSpringProject.repository;

import com.itSchool.finalSpringProject.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member,Long> {

}
