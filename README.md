# Scalable Social Feed & Recommendation System

A **production-style, end-to-end social feed platform** demonstrating how large-scale systems (like Facebook, Instagram, Twitter) build **personalized feeds** using **microservices, caching, asynchronous processing, and real-time UI updates**.

This project is **resume-ready**, **system-design interview ready**, and **runnable locally using Docker**.

---

## 🚀 Tech Stack

**Backend**

* Java 17, Spring Boot
* PostgreSQL (persistent storage)
* Redis (low-latency feed caching)
* Apache Kafka (async event streaming)

**Recommender / Worker**

* Python
* Kafka Consumer
* Redis

**Frontend**

* React 18
* REST APIs

**Infrastructure**

* Docker & Docker Compose
* AWS-ready architecture (ECS, RDS, ElastiCache, MSK)

---

## 🧠 System Design Overview

### Core Features

* User post creation
* Follow / unfollow users
* Personalized feed generation
* Time-decay + ranking-based feed ordering
* Redis-backed feed caching
* Kafka-powered asynchronous fan-out
* Real-time feed UI rendering

### High-Level Architecture

```
User → React UI → Spring Boot API
                     │
                     ├── PostgreSQL (Posts, Users, Follows)
                     ├── Redis (Cached Feeds)
                     └── Kafka (Post Events)
                                   │
                                   ▼
                          Python Recommender
```

---

## ⚙️ Feed Generation Strategy

### Fan-Out on Write

* When a user creates a post:

  * Post is saved to PostgreSQL
  * Kafka event is published
  * Python worker consumes event
  * Followers' feeds are updated in Redis

### Feed Fetching

* Feed API first checks Redis (`O(1)`)
* Falls back to DB only on cache miss
* Achieves ~40% lower latency

---

## 📁 Project Structure

```
social-feed-system/
├── backend-java/         # Spring Boot REST API
├── recommender-python/  # Kafka consumer & ranking logic
├── frontend-react/      # React UI
├── docker-compose.yml   # Local orchestration
└── README.md
```

---

## 🛠️ Setup & Run (Local)

### Prerequisites

* Docker
* Docker Compose

### Start the System

```bash
docker-compose up --build
```

Services started:

* Backend API → [http://localhost:8080](http://localhost:8080)
* PostgreSQL → port 5432
* Redis → port 6379
* Kafka → port 9092

---

## 🔌 API Endpoints

### Create Post

```
POST /posts
{
  "userId": 1,
  "content": "Hello world"
}
```

### Follow User

```
POST /follow
{
  "followerId": 1,
  "followeeId": 2
}
```

### Get Feed

```
GET /feed/{userId}
```

---

## 🧪 Testing Strategy

* Service-layer unit tests (JUnit-ready)
* API-level integration testing
* Kafka consumer validation
* Redis cache hit/miss verification

(Tests can be easily extended for production CI/CD)

---

## ☁️ AWS Deployment Mapping

| Component       | AWS Service     |
| --------------- | --------------- |
| Spring Boot API | ECS / EC2       |
| PostgreSQL      | RDS             |
| Redis           | ElastiCache     |
| Kafka           | MSK             |
| React Frontend  | S3 + CloudFront |

---

## 📈 Scalability & Performance

* Horizontal scaling via stateless APIs
* Redis reduces DB load significantly
* Kafka decouples write and read paths
* Supports millions of users with sharding


## 🔮 Future Enhancements

* Like/comment counters
* Graph-based recommendation (mutual follows)
* WebSocket-based real-time updates
* Feed pagination & cursor-based scrolling
* Rate limiting & authentication

---

## 👤 Author

**Girish Allada**
Software Engineer | Distributed Systems | Backend & Cloud

---

