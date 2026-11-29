
# Multithreaded Chat Application

## Project Description

The Multithreaded Chat Application is a Python-based project designed to enable real-time communication between multiple users. It uses socket programming to establish communication between the server and clients and multithreading to handle multiple client connections simultaneously. Each client is managed by a separate thread, allowing users to send and receive messages without interrupting other users. The application provides features such as connecting to the server, sending and receiving messages, broadcasting messages to connected users, and disconnecting from the chat. This project helps understand important concepts such as client-server architecture, network communication, concurrency, and multithreading in Python.

## Objectives

- To enable real-time communication between multiple users.
- To implement client-server communication using socket programming.
- To handle multiple clients simultaneously using multithreading.
- To understand networking and concurrent programming concepts.

## Technologies Used

- Python
- Socket Programming
- Multithreading
- TCP/IP Protocol

## Features

- Multiple clients can connect to the server.
- Users can send and receive messages in real time.
- The server handles multiple clients simultaneously.
- Messages can be broadcast to connected users.
- Users can disconnect from the chat.

## Project Structure

```text
Multithreaded Chat Application/
│
├── server.py
├── client.py
└── README.md
```

## How to Run the Application

### Step 1: Start the Server

Open the terminal and run:

```bash
python server.py
```

### Step 2: Start the Client

Open another terminal and run:

```bash
python client.py
```

To connect multiple users, open multiple terminals and run the client program in each terminal.

## Conclusion

The Multithreaded Chat Application demonstrates how socket programming and multithreading can be used to develop a real-time communication system. It provides practical experience in client-server architecture, concurrent programming, and network communication using Python.
