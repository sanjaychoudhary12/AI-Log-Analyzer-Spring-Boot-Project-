# 🧠 AI Log Analyzer (Spring Boot Project)

## 🚀 Overview

AI Log Analyzer is a backend system that helps developers quickly analyze application logs and identify errors, root causes, and suggested fixes using AI.

Instead of manually debugging large log files, this system extracts important log lines and provides structured insights.

---

## 🎯 Features

* 📁 Upload log files (.log, .txt)
* 📝 Analyze raw log text directly (no file required)
* 🔍 Automatic log parsing (ERROR / Exception detection)
* 🤖 AI-powered analysis (summary, root cause, suggestions)
* 📊 Structured JSON response
* 🗄️ Stores logs and analysis in database
* 📄 Swagger API documentation

---

## 🛠️ Tech Stack

* **Backend:** Java, Spring Boot
* **Database:** MySQL
* **API Docs:** Swagger (Springdoc OpenAPI)
* **Build Tool:** Maven
* **AI Integration:** OpenAI (mocked for development)

---

## 🧱 Architecture

```
Controller → Service → Parser → AI Service → Repository → Database
```

---

## 🔁 API Flow

### 1️⃣ Upload Log File

```
POST /api/logs/upload
```

### 2️⃣ Analyze Logs

```
POST /api/analysis/{logId}
```

### 3️⃣ Get Analysis Result

```
GET /api/analysis/{logId}
```

### 4️⃣ Analyze Raw Logs

```
POST /api/logs/raw
```

---

## 📥 Sample Request (Raw Logs)

```json
"ERROR NullPointerException at UserService.java:45\nERROR DB connection failed"
```

---

## 📤 Sample Response

```json
{
  "summary": "Multiple errors detected",
  "rootCause": "NullPointerException due to null object",
  "suggestion": "Add null checks and validate inputs",
  "severity": "HIGH"
}
```

---

## ⚙️ Setup Instructions

1. Clone the repository
2. Create MySQL database:

```
CREATE DATABASE log_analyzer;
```

3. Configure `application.yml`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/log_analyzer
spring.datasource.username=root
spring.datasource.password=your_password
```

4. Run the application
5. Open Swagger:

```
http://localhost:8080/swagger-ui/index.html
```

---

## ⚠️ Challenges Faced

* Handling file path issues (relative vs absolute path)
* Managing duplicate analysis records
* Parsing AI responses into structured format
* Handling API rate limits (429 errors)

---

## 💡 Improvements (Future Scope)

* JWT Authentication
* Redis caching
* Async processing (Kafka/RabbitMQ)
* Real AI integration (production-ready)
* Severity scoring system

---

## 🧠 Key Learnings

* Clean architecture (Controller → Service → Repository)
* File handling in Java
* REST API design best practices
* Debugging real-world backend issues
* AI integration patterns

---

## 👨‍💻 Author

Built by Sanjay Kumar

---
