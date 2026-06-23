package com.sysftech.saas.member.repository;

import com.sysftech.saas.member.entity.MemberLevel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberLevelRepository extends JpaRepository<MemberLevel, Long> {
    // 自定义查询方法
}
