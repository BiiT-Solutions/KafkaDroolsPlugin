package com.biit.drools.plugin;

import com.biit.eventstructure.event.BasicEvent;
import java.util.Date;

public class NextBestAction extends BasicEvent {
  private String action;
  
  public NextBestAction(String id, Date creationTime) {
    super(id, creationTime);
  }
  
  public NextBestAction() {}
  
  public String getAction() {
    return this.action;
  }
  
  public void setAction(String action) {
    this.action = action;
  }
}
