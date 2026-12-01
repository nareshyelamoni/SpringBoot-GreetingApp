# Spring Boot Greeting Application

## 📌 Project Overview

The **Spring Boot Greeting Application** is a simple web application developed using Spring Boot MVC and JSP.

This application displays personalized greetings based on the current time of the day. It uses Java's `LocalTime` API to determine whether to display Good Morning, Good Afternoon, Good Evening, or Good Night.

The application follows a layered architecture using Controller, Service, and Configuration classes.

## 🚀 Technologies Used

- Java 25
- Spring Boot 4.2.0
- Spring MVC
- JSP (JavaServer Pages)
- Apache Tomcat 11
- Maven
- Eclipse IDE

## ✨ Features

- Displays personalized greetings.
- Generates greetings based on time of the day.
- Uses Spring MVC for handling web requests.
- Uses JSP to display dynamic content.
- Implements Dependency Injection using `@Autowired`.
- Uses Java `LocalTime` API.
- Follows a layered architecture.

## 🕒 Greeting Logic

The application displays greetings according to the following time conditions:

| Time | Greeting |
|---|---|
| 12:00 AM – 11:59 AM | Good Morning |
| 12:00 PM – 3:59 PM | Good Afternoon |
| 4:00 PM – 7:59 PM | Good Evening |
| 8:00 PM – 11:59 PM | Good Night |

## 📂 Project Structure

```text
GreetingApp/
│
├── src/main/java/
│   └── com/naresh/
│       │
│       ├── GreetingAppApplication.java
│       │
│       ├── config/
│       │   └── DateTimeConfig.java
│       │
│       ├── controller/
│       │   └── GreetingController.java
│       │
│       └── service/
│           ├── IGreetingService.java
│           └── GreetingService.java
│
├── src/main/resources/
│   └── application.properties
│
├── src/main/webapp/
│   └── view/
│       └── home.jsp
│
├── pom.xml
└── README.md
```

## ⚙️ Application Configuration

The application uses the following configuration in `application.properties`:

```properties
spring.application.name=GreetingApp

spring.mvc.view.prefix=/view/
spring.mvc.view.suffix=.jsp

server.servlet.context-path=/GreetingApp
server.port=8484
```

## 🔄 Application Workflow

1. The user accesses the `/wishes` URL.
2. The `GreetingController` handles the incoming request.
3. The controller calls the `IGreetingService` interface.
4. The `GreetingService` implementation determines the greeting based on the current time.
5. The greeting message is added to the Model.
6. The controller returns the `home.jsp` view.
7. JSP displays the personalized greeting in the browser.

## ▶️ How to Run the Project

**Step 1:** Clone the repository.

```bash
git clone https://github.com/nareshyelamoni/SpringBoot-GreetingApp.git
```

**Step 2:** Open the project in Eclipse IDE.

**Step 3:** Update Maven dependencies.

```bash
mvn clean install
```

**Step 4:** Run the main Spring Boot application class:

`GreetingAppApplication.java`

**Step 5:** Open your browser and access:

```text
http://localhost:8484/GreetingApp/wishes
```

## 🖥️ Sample Output

```text
Good Morning Praneetha
```

*The greeting changes according to the time of the day.*

## 📚 Concepts Practiced

- Spring Boot Application Development
- Spring MVC Architecture
- Controller and Service Layer
- Interface and Implementation
- Dependency Injection
- Java Configuration using `@Configuration` and `@Bean`
- Model Interface
- JSP View Resolution
- Java LocalTime API

## 👨‍💻 Author

**Naresh Yelamoni**

- GitHub: https://github.com/nareshyelamoni

---

⭐ If you find this project useful, feel free to explore and learn from it.
