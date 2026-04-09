# Basic Network Design - Cisco Packet Tracer Simulator

A professional Java-based network troubleshooting and topology simulation project.

## 📂 Directory Structure
- `src/`: Core Java simulation logic.
- `web/`: Visual topology dashboard (HTML/CSS/JS).
- `bin/`: Compiled bytecode.

## 🚀 Getting Started

### Prerequisites
- JDK 8 or higher.
- A modern web browser.

### Running the Java Simulation
To run the network connectivity and troubleshooting verification:
```powershell
# Compile and Run
javac -d bin src/*.java
java -cp bin NetworkSimulatorApp
```

### Viewing the Dashboard
You have two ways to view the visual topology:

**Option A: Direct Open**
- Go to the `web/` folder and double-click `index.html`.

**Option B: Using a Development Server (Recommended)**
If you want to run it as a web app:
```powershell
npm run dev
```
This will start a local server at `http://localhost:3000` (or similar).

## 🛠️ Features
- **LAN Topology**: Dual-router design with intermediate switches and endpoints.
- **Subnetting**: Full IP subnet validation and routing simulation.
- **Diagnostics**: Automated troubleshooting engine for network issues.
- **Modern UI**: Dark-themed, responsive dashboard.
