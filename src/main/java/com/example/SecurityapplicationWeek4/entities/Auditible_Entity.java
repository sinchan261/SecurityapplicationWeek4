package com.example.SecurityapplicationWeek4.entities;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.envers.Audited;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;

@MappedSuperclass
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
@Audited
public class Auditible_Entity {
    @CreatedDate
    @Column(nullable=false,updatable = false)
    private LocalDate createdDate;
    @LastModifiedDate
    private LocalDate updatedDate;
    @CreatedBy
    private String CreatedBy;
    @LastModifiedBy
    private String updatedBy;

}
