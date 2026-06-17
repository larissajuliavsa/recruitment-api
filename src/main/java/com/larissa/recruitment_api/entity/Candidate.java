package com.larissa.recruitment_api.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "candidates")
@Getter
@Setter
public class Candidate {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String name;
  private String email;
  private String phone;
  private String state;
  private String technology;
  private String seniority;
  private Boolean favorite;
  private String resumeName;

  @Column(columnDefinition = "TEXT")
  private String resumeUrl;
}
