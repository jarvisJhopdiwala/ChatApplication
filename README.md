# Chat Application

A Spring Boot-based real-time chat application with support for one-to-one and group conversations.

## Features

- **Chat Rooms**: Create and manage chat rooms with multiple participants
- **Messaging**: Send and receive messages within chat rooms
- **User Management**: Add/remove participants from chat rooms
- **Message Status Tracking**: Track message delivery status with timestamps
- **In-Memory Data Store**: Fast, lightweight data persistence

## Project Structure

```
src/main/java/io/syphenlm12/chatapplication/
├── ChatApplication.java           # Main Spring Boot application
├── database/                       # Data storage layer
│   ├── CacheAccessCommands.java
│   └── InMemoryDataStore.java
├── models/                         # Data models
│   ├── entities/                   # Domain entities (ChatRoom, Message, User)
│   ├── enums/                      # Enumerations (ChatType, DeliveryStatus)
│   └── requests/                   # Request DTOs
├── repository/                     # Data access layer
│   ├── ChatRoomRepository.java
│   ├── MessageRepository.java
│   └── impl/                       # Repository implementations
├── resources/                      # REST endpoints
│   └── ChatResource.java
└── services/                       # Business logic layer
    ├── ChatRoomService.java
    ├── MessageService.java
    └── impl/                       # Service implementations
```

## Getting Started

### Prerequisites

- Java 11 or higher
- Maven 3.6+
- Spring Boot 2.7+

### Installation

1. Clone the repository
2. Navigate to the project directory
3. Run: `mvn clean install`

### Running the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Chat Room Management

- **Create Chat Room**: `POST /chat/add/chatroom`
  ```json
  {
    "chatType": "ONE_TO_ONE",
    "participantUserIds": ["U1", "U2"]
  }
  ```

- **Add Participant**: `GET /chat/add/participant/chatroom/userId?chatRoomId={id}&userId={userId}`

- **Get Chat Room**: `GET /chat/get/chatroom/chatRoomId?chatRoomId={id}`

## Technologies Used

- **Spring Boot** - Web framework
- **Lombok** - Code generation
- **Maven** - Build tool

## Future Enhancements

- Persistent database (PostgreSQL/MongoDB)
- WebSocket support for real-time messaging
- User authentication and authorization
- Message encryption
- Notification system
