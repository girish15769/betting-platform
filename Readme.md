# Betting Platform – Kafka & RocketMQ (Spring Boot)

## 📌 Overview

This project is a **simplified betting settlement platform** built using **Spring Boot**, **Apache Kafka**, and **Apache RocketMQ**.

The system demonstrates an **event-driven architecture** where:

* Event outcomes are published to Kafka
* Bets are settled asynchronously
* Settlement events are *intended* to be published to RocketMQ

⚠️ **Note**: Due to local environment limitations, **RocketMQ could not be fully started**, so the settlement payload is **logged instead of being published**. This behavior is intentional and documented.

---

## 🧱 Architecture

```
REST API
   │
   ▼
Kafka Producer  →  Kafka Topic (event-outcome-topic)
                        │
                        ▼
                Kafka Consumer
                        │
                        ▼
                Bet Settlement Service
                        │
                        ▼
          RocketMQ Producer (LOGGED)
```

---

## 🛠 Tech Stack

* Java 17
* Spring Boot 2.7.x
* Apache Kafka (KRaft mode, local)
* Apache RocketMQ (optional / mocked)
* Maven

---

## 📂 Project Structure

```
src/main/java/com/example/betting_platform
 ├── controller        # REST APIs
 ├── domain            # Domain models
 ├── kafka             # Kafka producer & consumer
 ├── rocketMq          # RocketMQ producer (logged)
 ├── repository        # In-memory bet store
 ├── service           # Settlement logic
 └── BettingApplication.java
```

---

## 🚀 How It Works

1. A REST API publishes an **event outcome**
2. The outcome is sent to **Kafka**
3. A Kafka consumer processes the event
4. Related bets are fetched
5. Settlement is calculated
6. Settlement payload is **logged** (RocketMQ placeholder)

---

## 🔄 RocketMQ Handling (Important)

### ❌ Issue

RocketMQ could not be reliably started in the local environment due to:

* Configuration issues with SpringBoot
* NameServer/Broker startup instability

### ✅ Solution Used

Instead of failing the application:

* RocketMQ integration is **log-based fallback**
* Settlement payloads are printed to logs

```java
log.info("Settlement payload: {}", settlement);
```

This keeps the **event-driven contract intact** while allowing the application to run end-to-end.

📌 This approach is acceptable for assignments and clearly documented here.

---

## 🔧 Configuration

### Kafka (`application.yml`)

```yaml
spring:
  kafka:
    bootstrap-servers: localhost:9092
    producer:
      key-serializer: org.apache.kafka.common.serialization.StringSerializer
      value-serializer: org.springframework.kafka.support.serializer.JsonSerializer
    consumer:
      group-id: betting-group
      auto-offset-reset: earliest
      value-deserializer: org.springframework.kafka.support.serializer.JsonDeserializer
      properties:
        spring.json.trusted.packages: "*"
```

### RocketMQ (Disabled / Optional)

```yaml
rocketmq:
  enabled: false
  name-server: localhost:9876
```

---

## ▶️ Running the Application

### 1️⃣ Start Kafka

```bash
bin/kafka-server-start.sh config/kraft/server.properties
```

### 2️⃣ Create Topic

```bash
bin/kafka-topics.sh --create \
--topic event-outcome-topic \
--bootstrap-server localhost:9092 \
--partitions 3 \
--replication-factor 1
```

### 3️⃣ Run Spring Boot App

```bash
mvn spring-boot:run
```

---

## 📮 Sample API Request

```bash
curl --location 'http://localhost:8080/events/outcome' \
--header 'Content-Type: application/json' \
--data '{
  "eventId": "EVT1",
  "eventName": "Cricket",
  "eventWinnerId": "EVTWIN1"
}'
```

---

## 📄 Sample Log Output

```
2026-01-17T23:17:58.820+05:30  INFO 11709 --- [betting-platform] [ntainer#0-0-C-1] c.e.b.rocketMq.SettlementProducer        : Settlement published: {
  "betId": "BET1",
  "status": "LOST",
  "payout": 0.0
}
2026-01-17T23:17:58.821+05:30  INFO 11709 --- [betting-platform] [ntainer#0-0-C-1] c.e.b.rocketMq.SettlementProducer        : Settlement published: {
  "betId": "BET2",
  "status": "WON",
  "payout": 100.0
}
```

---

## ✅ Assumptions

* In-memory data store used for bets
* No authentication / authorization
* RocketMQ is optional and mocked
* Kafka is the primary messaging backbone
* Focus on clarity and correctness over completeness

---

## 🔮 Future Improvements

* Enable RocketMQ with Docker Compose
* Persistent database (PostgreSQL)
* Exception Handling
* Unit Tests and Integration tests
* Schema Registry (Avro / Protobuf)
* Observability (metrics, tracing)

---

## 👤 Author

**Girish K J**

---

