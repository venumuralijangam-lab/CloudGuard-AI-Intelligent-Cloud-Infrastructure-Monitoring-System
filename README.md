# CloudGuard AI — AI-assisted Cloud Infrastructure Monitoring

A portfolio starter demonstrating an infrastructure monitoring dashboard with React, Java Spring Boot, MySQL and Redis.

## Included
- Responsive monitoring dashboard for CPU, memory, disk and network metrics.
- Demo telemetry generated locally every 15 seconds (no cloud credentials required).
- Metrics history and alert persistence in MySQL.
- Redis caching of latest metrics (15-second TTL).
- Rule-based operational insight recommendations.
- Alert resolution and cache invalidation APIs.

**Transparency:** This starter uses simulated telemetry and rule-based insights. It is not yet connected to AWS/Azure/GCP and does not call a generative AI model. Add a cloud metrics adapter and an LLM provider before describing it as live cloud monitoring or generative AI.

## Requirements
- JDK 17+
- Maven 3.9+
- Node.js 20+
- Docker Desktop

## Run locally (Windows)
1. Start Docker Desktop.
2. Open terminal in the project root (same folder as docker-compose.yml).
3. Start MySQL and Redis:
   ```powershell
   docker compose up -d
   docker ps
   ```
4. Start backend in terminal 1:
   ```powershell
   cd backend
   mvn spring-boot:run
   ```
   Test `http://localhost:8080/api/health`
5. Start frontend in terminal 2:
   ```powershell
   cd frontend
   npm install
   npm run dev
   ```
6. Open `http://localhost:5173`.

## API endpoints
- `GET /api/health`
- `GET /api/metrics`
- `GET /api/history`
- `GET /api/alerts`
- `GET /api/insights`
- `PATCH /api/alerts/{id}/resolve`
- `DELETE /api/cache`

## Verify Redis
```powershell
docker exec -it cloudguard-redis redis-cli
KEYS *
TTL <cache-key>
```

## Next production steps
1. Replace demo telemetry with AWS CloudWatch, Azure Monitor or Google Cloud Monitoring using read-only IAM/service credentials.
2. Add a real LLM incident-analysis service (keep API keys in environment variables).
3. Add authentication, tenant isolation, audit logs and rate limits.
4. Add Prometheus/Grafana or OpenTelemetry instrumentation.
5. Deploy backend and managed Redis/MySQL; deploy frontend separately.

Never commit cloud credentials, database passwords or model API keys.
