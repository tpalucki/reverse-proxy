# Interview Task: Extensible Reverse Proxy

## 🎯 Objective
Design and implement a lightweight, extensible HTTP Reverse Proxy. Your implementation should start with a basic single-host forwarder and evolve incrementally into a resilient gateway supporting multi-host routing, load balancing, rate limiting, secure termination, and real-time observability.

---

## 🚀 Evolution Phases

### 🛠️ Phase 1: Core Routing (Single vs. Multi-Host)
* **Single-Host Forwarding:** Accept incoming traffic on a local port and proxy all requests to a single, static backend service.
* **Path-Based Routing:** Extend the proxy to evaluate the incoming URL path prefix and route traffic to different backend service pools accordingly.
    * *Example:* Requests starting with `/api/v1/*` route to **Backend Pool A**, while `/assets/*` route to **Backend Pool B**.

### ⚖️ Phase 2: Load Balancing
When a backend pool contains multiple host replicas, distribute incoming traffic to share the load.
* **Round-Robin:** Implement a standard round-robin selection algorithm to cycle through available healthy hosts sequentially.
* **Extensibility:** Abstract your load balancer architecture using interfaces/strategies so alternative algorithms (e.g., *Least Connections*, *Random*) can be swapped in seamlessly without rewriting core proxy logic.

### 🛑 Phase 3: Rate Limiting
Protect the backend infrastructure by throttling incoming client requests at the proxy layer before they reach the services.
* Implement a rate-limiting algorithm (e.g., *Token Bucket* or *Leaky Bucket*).
* Support tracking and limiting based on the client's IP address or a specific identification header.
* Return a standard `429 Too Many Requests` HTTP status code when the limit is breached.

### 🔒 Phase 4: SSL/TLS Termination
* Configure the proxy server to listen for secure `HTTPS` client connections.
* Handle the cryptographic handshake and terminate the SSL/TLS session at the proxy layer, then forward the unencrypted traffic over standard `HTTP` to the internal backend services.

### 📊 Phase 5: Metrics & Monitoring (Observability)
To ensure system health and understand traffic behavior, expose an internal metrics endpoint (e.g., `/metrics` scraping endpoint or an internal telemetry module) tracking:
* **Traffic Volumetrics:** Total incoming request count, broken down by path, backend host, and HTTP status codes (2xx, 4xx, 5xx).
* **System Telemetry:** Real-time memory allocation, active goroutines/threads, and CPU utilization.
* **Security & Failure Events:** Number of total requests rejected by rate limiting (`429` events), dropped requests, and TLS handshake failures.

---

## 🛠️ Evaluation Criteria
* **Architecture & Clean Code:** How isolated are the modules? Can a new load balancing strategy, middleware rule, or tracking metric be injected without modifying unrelated code?
* **Concurrency & Thread Safety:** Does the implementation safely manage shared states (e.g., round-robin counters, rate-limit buckets, telemetry counters) across multiple concurrent request routines?
* **Header Handling:** Correct preservation, modification, and appending of HTTP headers (such as `Host`, `X-Forwarded-For`, and `X-Forwarded-Proto`).
* **Performance Impact of Monitoring:** Are metrics gathered asynchronously or using lock-free primitives (e.g., atomics) so telemetry collection doesn't significantly bottleneck the hot path of proxy traffic?

## Stack
* **Javalin** as the HTTP server/client framework.
* **Hoplite Kotlin** as configuration management. 