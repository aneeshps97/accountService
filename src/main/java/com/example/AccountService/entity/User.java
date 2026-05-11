package com.example.AccountService.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.List;

@Entity

@Table(name = "users",uniqueConstraints = {
        @UniqueConstraint(columnNames = "email")
})
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;
    @Column
    private String name;
    @Column
    private String email;
    @Column
    private String password;
    //if we give this updatable = false this column will not get used the update  query
    @CreatedBy
    @Column(updatable = false)
    private String cratedBy;
    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedBy
    @Column(insertable = false)
    private String updatedBy;
    @LastModifiedDate
    @Column(insertable = false)
    private LocalDateTime updatedAt;
}
