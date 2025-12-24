# 🌤️ Weather API Service

A robust backend RESTful API built with **Java** and **Spring Boot** that fetches real-time weather data from the [Visual Crossing API](https://www.visualcrossing.com/). This application utilizes **Redis** for caching to optimize performance, reduce latency, and minimize external API calls.

## 🚀 Key Features

* **Real-time Weather Data:** Integrates with Visual Crossing to retrieve accurate weather forecasts and historical data.
* **Redis Caching:** Implements caching strategies to store API responses, significantly reducing response times for frequently requested locations.
* **RESTful Architecture:** Follows standard REST principles for predictable resource-oriented URLs.
* **Error Handling:** Comprehensive exception handling for upstream API failures or invalid requests.

## 🛠️ Tech Stack

* **Language:** Java
* **Framework:** Spring Boot
* **Database/Cache:** Redis
* **Build Tool:** Maven
* **External API:** Visual Crossing Weather API

## ⚙️ Architecture

The application acts as a proxy and caching layer between the client and the Visual Crossing API.

1.  **Client** sends a request (e.g., "Get weather for London").
2.  **App** checks **Redis Cache**:
    * *Hit:* Returns cached data immediately.
    * *Miss:* Fetches fresh data from **Visual Crossing**.
3.  **App** saves the fresh data to Redis (with a TTL/expiration) and returns it to the client.

## 📋 Prerequisites

Before running the application, ensure you have the following installed:

* [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/)
* [Redis Server](https://redis.io/download/) (running locally or via Docker)
* [Maven](https://maven.apache.org/) or [Gradle](https://gradle.org/)
* A valid **API Key** from Visual Crossing.

## 🔧 Installation & Setup

1.  **Clone the repository**
    ```bash
    git clone [https://github.com/shlokmotwani/weather-api.git](https://github.com/shlokmotwani/weather-api.git)
    cd weather-api
    ```

2.  **Configure Environment Variables**
    Open `src/main/resources/application.properties` (or `application.yml`) and add your configuration.

    ```properties
    # Server Port
    server.port=8080

    # Visual Crossing API Configuration
    VISUAL_CROSSING_BASE_URL=[https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/](https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/)
    VISUAL_CROSSING_API_KEY=YOUR_VISUAL_CROSSING_API_KEY

    # Redis Configuration
    spring.data.redis.host=localhost
    spring.data.redis.port=6379
    ```

3.  **Run Redis**
    Ensure your Redis server is running. If you have Docker installed:
    ```bash
    docker run --name my-redis -p 6379:6379 -d redis
    ```

4.  **Build and Run the App**
    ```bash
    mvn spring-boot:run
    ```

## 🔌 API Endpoints

### Get Weather by City
Fetches the current weather forecast for a specific city.

* **URL:** `/api/weather/{city}`
* **Method:** `GET`
* **Example Request:**
    ```bash
    curl http://localhost:8080/api/weather/London
    ```
  * **Success Response (200 OK):**
      ```json
      {
          "address": "mumbai",
          "description": "Similar temperatures continuing with no rain expected.",
          "dew": 53.7,
          "humidity": 41.8,
          "sunrise": "07:08:43",
          "sunset": "18:07:35",
          "tempAvg": 79.7,
          "tempMax": 89.5,
          "tempMin": 73.3,
          "timezone": "Asia/Kolkata",
          "windSpeed": 13.4
      }
      ```