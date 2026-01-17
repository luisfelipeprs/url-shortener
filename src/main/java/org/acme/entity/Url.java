package org.acme.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "urls")
public class Url {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(unique = true, nullable = false, length = 10)
  private String code;

  @Column(nullable = false, length = 2048)
  private String sourceUrl;

  @Column(nullable = false)
  private LocalDateTime createdIn;

  public Url() {
    this.createdIn = LocalDateTime.now();
  }

  public Url(String sourceUrl, String code) {
    this.code = code;
    this.sourceUrl = sourceUrl;
    this.createdIn = LocalDateTime.now();
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getCode() {
    return this.code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  public String getSourceUrl() {
    return this.sourceUrl;
  }

  public void setSourceUrl(String sourceUrl) {
    this.sourceUrl = sourceUrl;
  }

  public LocalDateTime getCreatedIn() {
    return this.createdIn;
  }

  public void setCreatedIn(LocalDateTime createdIn) {
    this.createdIn = createdIn;
  }
}
