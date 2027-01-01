package com.cloudguard.model;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
public class Alert {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String severity; private String title; @Column(length=1000) private String description;
 private Instant createdAt; private boolean resolved;
 public Alert() {}
 public Alert(String severity,String title,String description){this.severity=severity;this.title=title;this.description=description;this.createdAt=Instant.now();this.resolved=false;}
 public Long getId(){return id;} public String getSeverity(){return severity;} public String getTitle(){return title;}
 public String getDescription(){return description;} public Instant getCreatedAt(){return createdAt;} public boolean isResolved(){return resolved;}
 public void setResolved(boolean v){resolved=v;}
}
