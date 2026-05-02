package com.vishwas.lms.lms.repository;

import com.vishwas.lms.lms.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
}
