package com.tim.skyscanner;

import io.dropwizard.testing.junit5.DropwizardExtensionsSupport;
import io.dropwizard.testing.junit5.ResourceExtension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import jakarta.ws.rs.core.Response;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(DropwizardExtensionsSupport.class)
class SearchResourceTest {

  private static final ResourceExtension RESOURCES =
      ResourceExtension.builder().addResource(new SearchResource()).build();

  @Test
  void search_requires_city_param() {
    Response r = RESOURCES.target("/search").request().get();
    assertEquals(200, r.getStatus());
    String body = r.readEntity(String.class);
    assertTrue(body.contains("Please provide"));
  }

  @Test
  void search_returns_results_for_city() {
    String body = RESOURCES.target("/search")
        .queryParam("city", "Tokyo")
        .request()
        .get(String.class);

    assertTrue(body.contains("Hotel"));
    assertTrue(body.contains("Tokyo"));
  }
}

