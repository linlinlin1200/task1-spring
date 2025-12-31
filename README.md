# Task 1 - Spring MVC Application

## How to Run

### Option 1: IntelliJ IDEA
1. Open project in IntelliJ IDEA
2. Wait for Maven dependencies to download
3. Run `Task1Application.java`
4. Open browser: `http://localhost:8080`

### Option 2: Command Line
```bash
mvn clean install
mvn spring-boot:run
```

---

## Technologies Used

- **Java:** 17
- **Spring Boot:** 3.2.1
- **Maven:** Build tool
- **Thymeleaf:** Template engine
- **Lombok:** Code simplification

---

## Project Structure

```
task1-spring-mvc/
├── src/main/
│   ├── java/pl/vistula/task1/
│   │   ├── Task1Application.java
│   │   └── controller/
│   │       └── HelloController.java
│   └── resources/
│       ├── static/images/
│       │   └── vistula.png
│       ├── templates/
│       │   └── greeting.html
│       └── application.properties
├── pom.xml
├── .gitignore
└── README.md
```

---

## Endpoints and Testing

### 1. Root Endpoint

**URL:** `http://localhost:8080/`  
**Method:** GET  
**Description:** Returns plain text response without using a view

**Code:**
```java
@GetMapping("/")
@ResponseBody
public String hello() {
    return "Hello World from Spring Boot!";
}
```

**What @ResponseBody does:**
- Returns data directly to HTTP response body
- Does not look for HTML template
- Suitable for REST API endpoints

**Screenshot:**

![Root Endpoint](screenshots/01-root-endpoint.png)

---

### 2. Greeting Endpoint (MVC Pattern)

**URL:** `http://localhost:8080/greeting`  
**Parameters:** `name` (optional, default: "Student")  
**Method:** GET  
**Description:** Demonstrates MVC pattern using Thymeleaf template

**Examples:**
- `http://localhost:8080/greeting` → Shows "Hello, Student!"
- `http://localhost:8080/greeting?name=Ali` → Shows "Hello, Ali!"
- `http://localhost:8080/greeting?name=Name` → Shows "Hello, Name!"

**Code:**
```java
@GetMapping("/greeting")
public String greeting(
        @RequestParam(name = "name", required = false, defaultValue = "Student") String name,
        Model model) {
    
    model.addAttribute("name", name);
    return "greeting";
}
```



**Screenshots:**

![Greeting Default](screenshots/02-greeting-default.png)  


![Greeting Custom Name](screenshots/03-greeting-custom.png)  


---

### 3. Info Endpoint

**URL:** `http://localhost:8080/info`  
**Method:** GET  
**Description:** Returns application information as plain text

**Code:**
```java
@GetMapping("/info")
@ResponseBody
public String info() {
    return "Task 1 - Spring MVC Application\n" +
           "Version: 1.0.0\n" +
           "Author: Vistula Student\n" +
           "Framework: Spring Boot 3.2.1";
}
```

**Screenshot:**

![Info Endpoint](screenshots/04-info-endpoint.png)

---

## MVC Pattern Explanation

### Flow Diagram:
```
Browser Request
    ↓
Controller (HelloController)
    ↓
Model (adds data)
    ↓
View (greeting.html)
    ↓
HTML Response → Browser
```

### Step-by-Step Example:

1. **Request:** User opens `http://localhost:8080/greeting?name=Ali`
2. **Controller:** `HelloController.greeting()` method receives request
3. **Model:** Adds `name="Ali"` to Model: `model.addAttribute("name", name)`
4. **View:** `greeting.html` template receives Model data
5. **Thymeleaf:** Processes `th:text="${name}"` and inserts "Ali"
6. **Response:** Browser receives rendered HTML

### Key Difference: @ResponseBody vs MVC

**With @ResponseBody:**
```java
@GetMapping("/")
@ResponseBody
public String hello() {
    return "Hello World";
}
```
→ Returns text directly to response body

**Without @ResponseBody (MVC):**
```java
@GetMapping("/greeting")
public String greeting(Model model) {
    model.addAttribute("name", "Ali");
    return "greeting";
}
```
→ Looks for `greeting.html` template and passes Model data

---

## Testing Instructions

### Test 1: Root Endpoint
1. Start application
2. Open: `http://localhost:8080/`
3. **Expected:** Plain text "Hello World from Spring Boot!"
4. **Verify:** `@ResponseBody` returns text directly

### Test 2: Greeting with Default Parameter
1. Open: `http://localhost:8080/greeting`
2. **Expected:** HTML page with "Hello, Student!"
3. **Verify:** Default value works

### Test 3: Greeting with Custom Parameter
1. Open: `http://localhost:8080/greeting?name=YourName`
2. **Expected:** HTML page with "Hello, YourName!"
3. **Verify:** Query parameter is processed correctly

### Test 4: Info Endpoint
1. Open: `http://localhost:8080/info`
2. **Expected:** Application information as text
3. **Verify:** Multi-line text response

---



## Code Annotations Explained

### @SpringBootApplication
```java
@SpringBootApplication
public class Task1Application { ... }
```
- Enables Spring Boot auto-configuration
- Enables component scanning
- Marks main application class

### @Controller
```java
@Controller
public class HelloController { ... }
```
- Marks class as Spring MVC controller
- Spring automatically detects during component scan
- Methods handle HTTP requests

### @GetMapping
```java
@GetMapping("/greeting")
public String greeting(...) { ... }
```
- Maps HTTP GET requests to method
- Specifies URL path
- Can have parameters

### @ResponseBody
```java
@ResponseBody
public String hello() { ... }
```
- Returns value directly to HTTP response
- Skips view resolution
- Used for REST API endpoints

### @RequestParam
```java
@RequestParam(name = "name", required = false, defaultValue = "Student")
```
- Extracts query parameter from URL
- Can set default value
- Can make optional with `required = false`

---


