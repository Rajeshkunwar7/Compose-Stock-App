# 📈 Stock Tracker App

A modern **Android Stock App** built entirely using **Jetpack Compose**, **Kotlin Flow**, and **Canvas** for custom chart rendering.  
This app demonstrates data handling by **reading stock data from a CSV file** and visualizing stock trends dynamically through an interactive graph.

---

## 🚀 Features

- **Jetpack Compose UI** – Fully declarative and responsive user interface.  
- **Kotlin Flow** – Reactive and asynchronous data handling.  
- **CSV Data Parsing** – Reads and converts stock data directly from a CSV file.  
- **Custom Canvas Charts** – Draws beautiful line graphs using Compose Canvas API.  
- **Real-Time Visualization** – Smoothly animates stock value changes.  
- **Material Design 3** – Elegant and consistent user interface with Material principles.

---

## 🧠 What I Learned

While developing this project, I learned:
- How to build custom charts and animations using **Canvas in Compose**  
- Handling and parsing **CSV files** efficiently in Kotlin  
- Managing data streams with **Kotlin Flow**  
- Applying **Material Design components** in Jetpack Compose  
- Structuring Compose-based projects for readability and performance

---

## 🧩 Tech Stack

| Layer | Technology |
|-------|-------------|
| **Language** | Kotlin |
| **UI Framework** | Jetpack Compose |
| **Reactive Streams** | Kotlin Flow |
| **Graphics** | Canvas (Compose) |
| **Data Source** | CSV File |

---

## 📊 Project Flow

1. **CSV Data Loading**  
   - Reads stock price data (e.g., date, open, close, volume) from a local CSV file.  
   - Parses and converts the data into domain models.

2. **Data Processing**  
   - Uses **Kotlin Flow** to emit processed stock data streams.  
   - Handles state updates for UI components.

3. **Graph Rendering**  
   - Displays stock trends using **Canvas** in Compose.  
   - Smooth animations for line charts and data transitions.

   ```bash
   git clone https://github.com/<your-username>/myrepo.git
