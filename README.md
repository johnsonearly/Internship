# 🗨️ Java Multi-Client Chatroom

A simple chatroom application built with **Java Sockets** that allows multiple clients to connect to a server and exchange messages in real time.

## 🚀 Features
- Server can handle multiple clients simultaneously using threads  
- Clients can send and receive messages in real time  
- Broadcast system: every message is relayed to all connected clients  
- Graceful client disconnect handling  
- Console-based interaction (no external libraries required)

## 🛠️ Tech Stack
- Java (Core, Sockets, Threads, I/O Streams)
- No external dependencies

## 📂 Project Structure
```

.
├── ServerSide.java   # Server application (handles clients & broadcasting)
└── Client.java       # Client application (connects to server & exchanges messages)

````

## ⚙️ How to Run

### 1️⃣ Compile the code
```bash
javac ServerSide.java Client.java
````

### 2️⃣ Start the server

On the machine that will act as the server:

```bash
java ServerSide
```

This will start the server on port `5000`.

### 3️⃣ Start the client(s)

On one or more machines (can be different laptops in the same network):

```bash
java Client
```

👉 Make sure to update the server IP in `Client.java`:

```java
Client client = new Client("SERVER_IP_ADDRESS", 5000);
```

* Use `127.0.0.1` if running on the same machine.
* Use LAN IP (like `192.168.x.x`) if connecting over Wi-Fi.

### 4️⃣ Chat 🎉

* Type a message in the client console and press Enter.
* All connected clients will see the message.
* Type `End` to disconnect.

## 📸 Example Output

**Server console:**

```
Server has started. Waiting for any client
Client connected /192.168.1.10
Client /192.168.1.11: Hello everyone!
Client /192.168.1.12: Hi 👋
```

**Client console:**

```
Connected successfully
[192.168.1.11] Hello everyone!
[192.168.1.12] Hi 👋
```

## 🔒 Notes on Security

* This project is for **learning purposes**.
* Messages are sent in **plain text** (no encryption).
* Avoid exposing your public IP. For internet use, consider tunneling tools (e.g., **ngrok**, **Tailscale**) or add **SSL/TLS**.

## 🧑‍💻 Author
Johnson 
