# Spring Boot Razorpay Payment Integration

A simple **Razorpay Payment Gateway Integration** built using **Spring Boot**. This project demonstrates how to create a Razorpay order from a Spring Boot REST API by accepting the payment amount from the client.

## 🚀 Features

* Spring Boot REST API
* Razorpay Payment Gateway integration
* Create Razorpay orders
* Accept payment amount through JSON request
* Convert INR amount into paise
* Razorpay API authentication using Key ID and Secret
* Configuration using `application.properties`

## 🛠️ Technologies Used

* Java
* Spring Boot
* Spring Web
* Maven
* Razorpay Java SDK
* REST API
* JSON
* IntelliJ IDEA / Eclipse

## 📂 Project Structure

```text
src
└── main
    └── java
        └── com.razorpay
            ├── controller
            │   └── PaymentController.java
            │
            ├── entity
            │   └── Payment.java
            │
            └── service
                └── PaymentService.java
```

## 🔄 Application Flow

```text
Client
   ↓
POST /payments
   ↓
PaymentController
   ↓
PaymentService
   ↓
RazorpayClient
   ↓
Razorpay API
   ↓
Order Created
   ↓
Order Response
```

## 📌 API Endpoint

### Create Razorpay Order

**POST**

```text
/payments
```

### Request Body

```json
{
    "amt": 500
}
```

The amount is provided in **Indian Rupees (INR)**.

For example:

```text
₹500
```

is converted to:

```text
500 × 100 = 50000 paise
```

because Razorpay expects the amount in the smallest currency unit.

### Example Response

A successful request returns the Razorpay order information as a JSON string.

Example:

```json
{
    "id": "order_xxxxxxxxxxxxxx",
    "entity": "order",
    "amount": 50000,
    "amount_paid": 0,
    "amount_due": 50000,
    "currency": "INR",
    "status": "created"
}
```

## ⚙️ Configuration

Add your Razorpay credentials to:

```text
src/main/resources/application.properties
```

Example:

```properties
razorpay.key.id=YOUR_RAZORPAY_KEY_ID
razorpay.key.secret=YOUR_RAZORPAY_KEY_SECRET
```

**Important:** Never upload your actual Razorpay Secret Key to GitHub.

For production projects, use environment variables or a secure secrets manager.

## 🔑 Getting Razorpay Credentials

Create a Razorpay account and obtain your API credentials from the Razorpay Dashboard.

Use **Test Mode** credentials while developing and testing the application.

## ▶️ Running the Project

### 1. Clone the repository

```bash
git clone https://github.com/mrasheed-dev/spring-boot-razorpay-payment-integration.git
```

### 2. Open the project

Open the project in:

* IntelliJ IDEA
* Eclipse
* Spring Tool Suite

### 3. Configure Razorpay credentials

Update:

```properties
razorpay.key.id=YOUR_KEY_ID
razorpay.key.secret=YOUR_KEY_SECRET
```

### 4. Run the Spring Boot application

Run the main Spring Boot application class.

The application will start on the default port:

```text
http://localhost:8080
```

## 🧪 Testing with Postman

Open Postman and create a request:

```text
POST http://localhost:8080/payments
```

Select:

```text
Body → raw → JSON
```

Then send:

```json
{
    "amt": 500
}
```

The application will create a Razorpay order for ₹500.

## 💡 Important Concept

Razorpay accepts the payment amount in **paise**, not rupees.

Therefore:

```java
object.put("amount", amt * 100);
```

For example:

```text
₹100  → 10000 paise
₹500  → 50000 paise
₹1000 → 100000 paise
```

## 📚 Learning Concepts Demonstrated

This project demonstrates:

* `@RestController`
* `@RequestMapping`
* `@PostMapping`
* `@RequestBody`
* `@Autowired`
* `@Service`
* `@Value`
* REST API development
* Dependency Injection
* Spring Boot configuration
* Third-party API integration
* Razorpay order creation
* JSON request/response handling

## 🔒 Security

Do not commit credentials such as:

```text
razorpay.key.id
razorpay.key.secret
```

A safer approach is to use environment variables.

Also consider adding your local configuration file to `.gitignore` if it contains secrets.

## 👨‍💻 Author

**Mohd Khizar Rasheed**

Java | Spring Boot | Full Stack Developer

---

⭐ If this project helped you understand Razorpay integration with Spring Boot, consider giving the repository a star.
