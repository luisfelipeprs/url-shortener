package org.acme.service;

import java.util.Optional;

import org.acme.dto.UrlRequest;
import org.acme.dto.UrlResponse;
import org.acme.entity.Url;
import org.acme.repository.UrlRepository;
import org.acme.utils.Base62Encoder;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class UrlService {
  @Inject
  UrlRepository urlRepository;

  @ConfigProperty(name = "app.base.url", defaultValue = "http://localhost:8080")
  String baseUrl;

  @Transactional
  public UrlResponse shortUrl(UrlRequest request) {
    Optional<Url> existingUrl = urlRepository.findBySourceUrl(request.getSourceUrl());
    if (existingUrl.isPresent()) {
      return toResponse(existingUrl.get());
    }
    Url url = new Url();
    url.setSourceUrl(request.getSourceUrl());
    url.setCode("Temp");
    urlRepository.persist(url);
    urlRepository.flush();
    
    String code = Base62Encoder.encode(url.getId());
    url.setCode(code);

    return toResponse(url);
  }

  public Optional<String> findSourceUrl(String code) {
    return urlRepository.findByCode(code).map(Url::getSourceUrl);
  }

  private UrlResponse toResponse(Url url) {
    String urlCurta = baseUrl + "/" + url.getCode();
    return new UrlResponse(
        url.getCode(),
        url.getSourceUrl(),
        urlCurta,
        url.getCreatedIn());
  }
}
