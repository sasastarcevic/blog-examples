package com.sasa.starcevic.blogexamples.springbeanscopes;

import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
public class SingletonScopedData {
  private final String id = UUID.randomUUID().toString();
  public String getId() { return id; }
}
