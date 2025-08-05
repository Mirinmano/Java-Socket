# 🔗 Java Socket Communication – Client-Server Chat

This project demonstrates a **simple persistent TCP socket communication** in Java. The `Client.java` and `Server.java` files allow two-way messaging between a client and a server until one of them types `"exit"` to terminate the connection.

---

## 🚀 Features

- Continuous message exchange between server and client
- Graceful termination on `"exit"` command
- Simple console-based chat logic
- Uses standard Java I/O and Socket APIs

---

## 📁 Files Overview

| File Name    | Description                                  |
|--------------|----------------------------------------------|
| `Server.java` | Starts the server and handles incoming client messages |
| `Client.java` | Connects to the server and interacts via message exchange |

---

## 💡 Prerequisites

- Java JDK 8 or above (class version 52.0 or higher)
- Command-line interface (Terminal, CMD, or PowerShell)

---

## 🛠️ How to Compile and Run

### ✅ Step 1: Compile with Java 8 compatibility
```bash
javac -source 1.8 -target 1.8 Server.java
javac -source 1.8 -target 1.8 Client.java
