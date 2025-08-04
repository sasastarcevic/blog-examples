package com.sasa.starcevic.blogexamples.springbeanscopes;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
@Scope("prototype")
public class PrototypeScopedData {
  private final String id = UUID.randomUUID().toString();
  public String getId() { return id; }
}
