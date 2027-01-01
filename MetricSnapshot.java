package com.cloudguard.model;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
public class MetricSnapshot {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private double cpu;
 private double memory;
 private double disk;
 private double network;
 private Instant capturedAt;
 public MetricSnapshot() {}
 public MetricSnapshot(double cpu,double memory,double disk,double network,Instant capturedAt) {
  this.cpu=cpu;this.memory=memory;this.disk=disk;this.network=network;this.capturedAt=capturedAt;
 }
 public Long getId(){return id;} public double getCpu(){return cpu;} public double getMemory(){return memory;}
 public double getDisk(){return disk;} public double getNetwork(){return network;} public Instant getCapturedAt(){return capturedAt;}
}
