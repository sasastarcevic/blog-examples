package com.sasa.starcevic.blogexamples.springbeanscopes;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;
import java.util.UUID;

@Component
@Scope(value = WebApplicationContext.SCOPE_SESSION, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class SessionScopedData {
  private final String id = UUID.randomUUID().toString();
  private String name = "Default";

  public String getId() { return id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
}