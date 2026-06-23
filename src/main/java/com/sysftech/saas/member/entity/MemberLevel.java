package com.sysftech.saas.member.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity(name = "member_level")
public class MemberLevel {
    @Id
    private Long id;

    private Long memberId;

    private String name;
    private Integer sortNo;
    private String desc;

    private Long createAt;
    
    private LocalDateTime createdTime;

    private Long updateAt;

    private LocalDateTime updatedTime;
}
