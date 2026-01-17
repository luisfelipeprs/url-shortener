package org.acme.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class UrlRequest {

  @NotBlank(message = "URL cannot be blank")
  @Pattern(regexp = "^https?://.*", message = "URL must start with http:// or https://")
  private String sourceUrl;

  public UrlRequest() {
  }

  public String getSourceUrl() {
    return sourceUrl;
  }

  public void setSourceUrl(String sourceUrl) {
    this.sourceUrl = sourceUrl;
  }
}
