
## 📌 Project Objective & Scope
The main objective of this project is to understand how In-Memory Data Stores operate by setting up a local Redis environment alongside its official management GUI (RedisInsight) via Docker. Furthermore, a Java client (Spring Data Redis / Lettuce) has been implemented to handle high-volume data operations efficiently.

The scope of the implementation includes:
- Deploying Redis and RedisInsight instances using Docker containers.
- Creating a structured `Person` data model.
- Implementing a high-volume data injection loop that serializes and inserts 10,000 dummy `Person` objects into Redis as JSON strings.
- Verifying data integrity by retrieving the stored objects back from the Redis cache.

---

## 🛠️ Tech Stack & Requirements
- **Java:** 17
- **Framework:** Spring Boot 3.3.1 (Core & Spring Data Redis)
- **Redis Driver:** Lettuce (In-built with Spring Data Redis)
- **Serialization:** Jackson Databind (JSON Object Mapper)
- **Containerization:** Docker & Docker Desktop
- **Management GUI:** RedisInsight

---

## 🚀 Getting Started & Local Setup

### 1. Prerequisites
Ensure that **Docker Desktop** is installed, configured, and running on your local machine.

### 2. Run Redis and RedisInsight Containers
Open your terminal or command prompt (CMD) and execute the following commands to pull and run the necessary official images:

```bash
# Start the official Redis container and expose its default port (6379)
docker run -d --name local-redis -p 6379:6379 redis:latest

# Start the official RedisInsight container and expose its web port (5540)
docker run -d --name local-redisinsight -p 5540:5540 redis/redisinsight:latest
