package com.example.SecurityapplicationWeek4.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.envers.Audited;

@Entity
@Table(name ="posts")
@Getter
@Setter
@Audited
public class PostEntity extends Auditible_Entity{
@Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

private String title;
//@NotAudited
//i just exclude the description from audited that means it will not tracked
//    who is actually changing
private String description;

@PrePersist
    void beforeSave(){

}
@PreUpdate
    void beforeUpdate(){

}
@PreRemove
    void beforeRemove(){

}

}
