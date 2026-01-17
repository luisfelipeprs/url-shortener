package org.acme.resource;

import org.acme.dto.UrlRequest;
import org.acme.dto.UrlResponse;
import org.acme.service.UrlService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;

@Path("/")
public class UrlResource {

  @Inject
  UrlService urlService;

  @POST
  @Path("/shorten")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public Response encurtar(@Valid UrlRequest request) {
    UrlResponse response = urlService.shortUrl(request);
    return Response.ok(response).build();
  }

  @GET
  @Path("/{codigo}")
  public Response redirecionar(@PathParam("codigo") String codigo) {
    return urlService.findSourceUrl(codigo)
        .map(urlOriginal -> Response
            .status(Response.Status.MOVED_PERMANENTLY)
            .location(URI.create(urlOriginal))
            .build())
        .orElse(Response.status(Response.Status.NOT_FOUND)
            .entity("URL não encontrada")
            .build());
  }
}