package org.acme.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Optional;

import javax.sql.DataSource;

import org.acme.entity.Url;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class UrlRepository implements PanacheRepository<Url> {

  @Inject
  DataSource dataSource;

  public Optional<Url> findByCode(String code) {
    String sql = """
        select * from urls where code = ?
        """;

    try (
        Connection connectionDatabase = dataSource.getConnection();
        PreparedStatement statement = connectionDatabase.prepareStatement(sql)) {
      statement.setString(1, code);
      ResultSet result = statement.executeQuery();
      System.out.println("Result da query here: " + result);
      if (!result.next()) {
        return null;
      }

      Url url = new Url();
      url.setId(result.getLong("id"));
      url.setCode(result.getString("code"));
      url.setSourceUrl(result.getString("sourceUrl"));
      url.setCreatedIn(result.getTimestamp("createdIn").toLocalDateTime());

      return Optional.of(url);
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }

  public Optional<Url> findBySourceUrl(String sourceUrl) {
    String sql = """
        select * from urls where sourceUrl = ?
        """;
    try (
        Connection connectionDatabase = dataSource.getConnection();
        PreparedStatement statement = connectionDatabase.prepareStatement(sql)) {
      statement.setString(1, sourceUrl);

      ResultSet result = statement.executeQuery();
      System.out.println("Query result here: " + result);

      if (!result.next()) {
        return Optional.empty();
      }

      var url = new Url();

      url.setId(result.getLong("id"));
      url.setCode(result.getString("code"));
      url.setSourceUrl(result.getString("sourceUrl"));
      url.setCreatedIn(result.getTimestamp("createdIn").toLocalDateTime());

      return Optional.of(url);
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }
}
