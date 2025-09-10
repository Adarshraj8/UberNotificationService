# 🚖 Uber Notification Service

The **Uber Notification Service** is responsible for handling all passenger notifications.  
Its main role is to keep passengers updated about the status of their rides after a driver accepts the booking.  

---

## ✨ Features

- 📩 Sends real-time notifications to passengers:
  - Driver accepted the ride
  - Driver is on the way
  - Driver arrived at pickup location
  - Ride started / ride completed
- 📡 Supports integration with multiple channels:
  - Push notifications
  - SMS
  - Email (optional / configurable)
- 🔗 Works seamlessly with the **Uber Booking Service** and **Uber Gateway Service**
- 🛡️ Ensures reliable and fault-tolerant delivery of notifications

---

## 🏗️ Architecture

- Receives **events** (ride accepted, ride update, etc.) from the Booking Service  
- Processes the events and generates corresponding **passenger notifications**  
- Communicates with external notification providers (like Twilio, Firebase, or email SMTP)  

---

## ⚙️ Tech Stack

- **Java / Spring Boot** (core service framework)  
- **Spring Cloud** (for microservice communication and Eureka discovery)  
- **RabbitMQ / Kafka** (event-driven notification delivery, if configured)  
- **JWT Authentication** via Uber Gateway  

---

## 🚀 Endpoints

| Method | Endpoint                  | Description                                |
|--------|---------------------------|--------------------------------------------|
| POST   | `/api/v1/notifications`   | Send a custom notification (admin/testing) |
| GET    | `/api/v1/notifications`   | Get recent notifications for a passenger   |

---

## 🔧 Setup & Run

1. Clone the repo  
   ```bash
   git clone https://github.com/Adarshraj8/uber-notification-service.git
   cd uber-notification-service
