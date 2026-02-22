//package com.security.StandardSecurity.entity;
//
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//import lombok.*;
//
//import java.time.LocalDateTime;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@ToString
//
////@Table(name="users")
//@Table(name = "users", schema = "db_schema")
//public class User {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//
//    private String username;
//    private String name;
//    private String email;
//    private String contactNumber;
//    private String password;
//    private LocalDateTime loginDate;
//    private Integer userTypeId;
//    private Integer roleId;
//    private Boolean isActive;
//
//    private Integer createdBy;
//    private Integer updatedBy;
//    private LocalDateTime createdDate;
//    private LocalDateTime updatedDate;
//
//}


package com.security.StandardSecurity.entity;

import jakarta.persistence.Entity; // <-- Add this import!
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

@Entity // 🔥 YOU ABSOLUTELY MUST HAVE THIS HERE!
@Table(name = "users", schema = "db_schema") // 🔥 Added the schema name to match your SQL!
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String username;
    private String name;
    private String email;
    private String contactNumber;
    private String password;
    private LocalDateTime loginDate;
    private Integer userTypeId;
    private Integer roleId;
    private Boolean isActive;

    private Integer createdBy;
    private Integer updatedBy;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;

}