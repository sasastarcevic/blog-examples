package com.sasa.starcevic.blogexamples.springbeanscopes;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

  @Autowired
  private SingletonScopedData singleton;

  // Important: ObjectProvider ensures prototype is fetched freshly
  @Autowired
  private ObjectProvider<PrototypeScopedData> prototypeProvider;

  @Autowired
  private RequestScopedData request;

  @Autowired
  private SessionScopedData session;

  public String getSingletonId() {
    return singleton.getId();
  }

  public String getPrototypeId() {
    return prototypeProvider.getObject().getId();
  }

  public String getRequestId() {
    return request.getId();
  }

  public String getSessionId() {
    return session.getId();
  }

  public SessionScopedData getSessionBean() {
    return session;
  }
}
