package org.acme.dto;

import java.time.LocalDateTime;

public class UrlResponse {
  private String code;
  private String sourceUrl;
  private String shortUrl;
  private LocalDateTime createdIn;

  public UrlResponse() {
  }

  public UrlResponse(String code, String sourceUrl, String shortUrl, LocalDateTime createdIn) {
    this.code = code;
    this.sourceUrl = sourceUrl;
    this.shortUrl = shortUrl;
    this.createdIn = createdIn;
  }

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  public String getSourceUrl() {
    return sourceUrl;
  }

  public void setSourceUrl(String sourceUrl) {
    this.sourceUrl = sourceUrl;
  }

  public String getShortUrl() {
    return shortUrl;
  }

  public void setShortUrl(String shortUrl) {
    this.shortUrl = shortUrl;
  }

  public LocalDateTime getCreatedIn() {
    return createdIn;
  }

  public void setCreatedIn(LocalDateTime createdIn) {
    this.createdIn = createdIn;
  }
}
