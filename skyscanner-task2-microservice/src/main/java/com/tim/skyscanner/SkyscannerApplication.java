package com.tim.skyscanner;

import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Environment;

public class SkyscannerApplication extends Application<SkyscannerConfiguration> {

  public static void main(String[] args) throws Exception {
    new SkyscannerApplication().run(args);
  }

  @Override
  public String getName() {
    return "skyscanner-microservice";
  }

  @Override
  public void run(SkyscannerConfiguration configuration, Environment environment) {
    environment.jersey().register(new SearchResource());
  }
}

