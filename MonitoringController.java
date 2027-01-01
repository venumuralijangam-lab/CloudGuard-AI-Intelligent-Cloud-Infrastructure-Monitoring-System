package com.cloudguard.controller;
import com.cloudguard.model.Alert;
import com.cloudguard.repo.AlertRepository;
import com.cloudguard.service.MonitoringService;
import org.springframework.cache.CacheManager;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api") @CrossOrigin(origins="http://localhost:5173")
public class MonitoringController {
 private final MonitoringService service; private final AlertRepository alerts; private final CacheManager cacheManager;
 public MonitoringController(MonitoringService s,AlertRepository a,CacheManager c){service=s;alerts=a;cacheManager=c;}
 @GetMapping("/metrics") public Map<String,Object> metrics(){return service.latest();}
 @GetMapping("/history") public List<Map<String,Object>> history(){return service.history();}
 @GetMapping("/alerts") public List<Alert> alerts(){return service.getAlerts();}
 @GetMapping("/insights") public Map<String,Object> insights(){return service.insights();}
 @PatchMapping("/alerts/{id}/resolve") public ResponseEntity<?> resolve(@PathVariable Long id){
  return alerts.findById(id).map(a->{a.setResolved(true);alerts.save(a);return ResponseEntity.ok(Map.of("message","Alert resolved"));})
   .orElseGet(()->ResponseEntity.notFound().build());
 }
 @DeleteMapping("/cache") public Map<String,String> clearCache(){if(cacheManager.getCache("latestMetrics")!=null)cacheManager.getCache("latestMetrics").clear();return Map.of("message","Redis metrics cache cleared");}
 @GetMapping("/health") public Map<String,String> health(){return Map.of("status","UP","application","CloudGuard AI API");}
}
