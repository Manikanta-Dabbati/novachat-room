# NovaChat (`ENE-ChatRoom`) — Real-Time 1-on-1 Chat

**NovaChat** is a lightweight real-time chat app built with **Java Spring Boot** and **WebSockets (STOMP + SockJS)**. Open it on two tabs or two phones on the same Wi-Fi, pick usernames, and send messages instantly without refreshing the page.

[![Java 17](https://img.shields.io/badge/Java-17-007396.svg?logo=openjdk&logoColor=white)](pom.xml)
[![Spring Boot 3.2](https://img.shields.io/badge/Spring%20Boot-3.2.5-6DB33F.svg?logo=springboot&logoColor=white)](pom.xml)
[![WebSocket](https://img.shields.io/badge/Real--Time-STOMP%20%2B%20SockJS-2563eb.svg)](src/main/java/com/chatapp/chat/config/WebSocketConfig.java)
[![H2](https://img.shields.io/badge/Database-H2%20(In--Memory)-4479A1.svg)](src/main/resources/application.properties)
[![Status](https://img.shields.io/badge/Status-Ongoing%20Prototype-amber.svg)](#what-works-today)

---

## What It Does (In Plain English)

- **Instant 1-on-1 messaging:** Messages appear live in both the sender's and receiver's chat windows over a WebSocket connection.
- **Saves conversations while running:** Messages are stored in an in-memory H2 database using deterministic conversation IDs (`userA_userB`).
- **Simple browser UI:** Dark-themed single-page Thymeleaf frontend (`chat.html`) ready to test across devices on your local network (`server.address=0.0.0.0`).

## What Works Today vs. Still To Do

| Feature | Status | Notes |
|---|---|---|
| Live 1-on-1 message delivery (`/app/send` → `/user/queue/messages`) | Working | Uses STOMP over SockJS |
| Saving messages in H2 + `GET /history/{conversationId}` API | Working | UI does not yet fetch past messages on reconnect |
| Online presence listener (`PresenceService`) | Partial | Tracks connect/disconnect events; not yet exposed to UI |
| Typing indicator | Planned | Frontend sends `/app/typing`; backend handler not yet wired |
| Read receipts (`markRead` / `DELIVERED` / `READ`) | Planned | Model/service scaffolding exists; not yet triggered |
| Login/authentication, XSS escaping & permanent database | Not built yet | Current prototype trusts query-param usernames & uses in-memory H2 |
| Automated tests | Not built yet | `src/test/java` is empty |

## How Messages Flow

```mermaid
flowchart LR
    A["Browser A (Alice)"] <-->|"STOMP / SockJS"| WS["Spring Boot Server\n(WebSocketConfig + ChatController)"]
    B["Browser B (Bob)"] <-->|"STOMP / SockJS"| WS
    WS --> DB[("In-Memory H2\nMessageRepository")]
```

## How to Run It Yourself

1. **Prerequisites:** Java 17+ (or 21) and Maven 3.9+ (or the included `./mvnw`).
2. **Start the server:**
   ```bash
   mvn spring-boot:run
   ```
3. **Open in two browsers or two devices:**
   - On this computer: `http://localhost:8080`
   - On your phone (same Wi-Fi/Hotspot): `http://<your-PC-IP>:8080`
4. Enter two usernames (e.g. `alice` and `bob`), connect, and start chatting!
