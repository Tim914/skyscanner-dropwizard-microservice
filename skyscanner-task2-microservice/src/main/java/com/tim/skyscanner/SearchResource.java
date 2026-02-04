package com.tim.skyscanner;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/search")
@Produces(MediaType.APPLICATION_JSON)
public class SearchResource {

  @GET
  public SearchResponse search(@QueryParam("city") String city) {
    if (city == null || city.isBlank()) {
      return new SearchResponse("Please provide ?city=", List.of());
    }

    // Mock results (looks realistic for a training task)
    var results = List.of(
        new Listing("Hotel Aurora", "hotel", city, 4.6),
        new Listing("Hoen Rentals", "rental", city, 4.2)
    );

    return new SearchResponse("ok", results);
  }

  public record Listing(String name, String type, String city, double rating) {}
  public record SearchResponse(String status, List<Listing> results) {}
}

