package com.cloudguard.service;
import com.cloudguard.model.*;
import com.cloudguard.repo.*;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.*;

@Service
public class MonitoringService {
 private final MetricRepository metrics; private final AlertRepository alerts;
 private final Random random=new Random();
 private double cpu=38,memory=54,disk=62,network=24;
 public MonitoringService(MetricRepository m,AlertRepository a){metrics=m;alerts=a;}
 @Scheduled(fixedRate=15000)
 public void collectDemoMetrics(){
  cpu=clamp(cpu+(random.nextDouble()*16-8)); memory=clamp(memory+(random.nextDouble()*8-4));
  disk=clamp(disk+(random.nextDouble()*2-0.4)); network=Math.max(2,network+(random.nextDouble()*12-6));
  MetricSnapshot s=metrics.save(new MetricSnapshot(cpu,memory,disk,network,Instant.now()));
  if(cpu>85) alerts.save(new Alert("CRITICAL","High CPU utilization","CPU usage crossed 85%. Review compute-heavy processes and scale capacity if needed."));
  else if(memory>82) alerts.save(new Alert("WARNING","Memory pressure detected","Memory usage is above 82%. Inspect memory growth and application workload."));
  else if(disk>90) alerts.save(new Alert("CRITICAL","Disk capacity warning","Disk utilization exceeded 90%. Review logs, backups and storage allocation."));
 }
 @Cacheable(cacheNames="latestMetrics")
 public Map<String,Object> latest(){
  MetricSnapshot s=metrics.findTop20ByOrderByCapturedAtDesc().stream().findFirst()
   .orElseGet(()->metrics.save(new MetricSnapshot(cpu,memory,disk,network,Instant.now())));
  return map(s);
 }
 public List<Map<String,Object>> history(){return metrics.findTop20ByOrderByCapturedAtDesc().stream().map(this::map).toList();}
 public List<Alert> getAlerts(){return alerts.findTop20ByOrderByCreatedAtDesc();}
 public Map<String,Object> insights(){
  Map<String,Object> m=latest(); double c=(double)m.get("cpu"), mem=(double)m.get("memory"), d=(double)m.get("disk");
  String status="Healthy",summary="Infrastructure metrics are within the configured demo thresholds.";
  List<String> actions=new ArrayList<>();
  if(c>85){status="Critical";summary="CPU utilization is high and may cause slow responses.";actions.add("Inspect top CPU-consuming processes.");actions.add("Consider horizontal scaling if traffic is sustained.");}
  else if(mem>82){status="Warning";summary="Memory utilization is elevated.";actions.add("Check for memory leaks and review heap usage.");actions.add("Increase memory limits if workload growth is expected.");}
  else if(d>90){status="Critical";summary="Disk usage is approaching capacity.";actions.add("Rotate or archive old logs.");actions.add("Expand storage after reviewing retention policy.");}
  else {actions.add("Continue monitoring CPU, memory and disk trends.");actions.add("Set alerts based on your service's normal baseline.");}
  return Map.of("status",status,"summary",summary,"recommendations",actions,"generatedAt",Instant.now().toString(),"engine","Rule-based AI demo");
 }
 private Map<String,Object> map(MetricSnapshot s){Map<String,Object> x=new LinkedHashMap<>();x.put("cpu",s.getCpu());x.put("memory",s.getMemory());x.put("disk",s.getDisk());x.put("network",s.getNetwork());x.put("capturedAt",s.getCapturedAt().toString());return x;}
 private double clamp(double v){return Math.max(5,Math.min(98,v));}
}
