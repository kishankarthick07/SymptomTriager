# Symptom Triager - Simple Health Assessment System

A Spring Boot web application for basic symptom triage and health assessment.

## 🎯 Features

- **Symptom Analysis**: Input symptoms and receive possible condition suggestions
- **REST API**: Complete API for managing users, symptoms, conditions, and submissions
- **Web Interface**: User-friendly Thymeleaf templates for symptom submission
- **Admin Functions**: Manage symptom-condition mappings
- **Reporting**: Analytics on popular symptoms and common conditions
- **Database Integration**: MySQL with JPA/Hibernate

## 🏗️ Tech Stack

- **Backend**: Spring Boot 3.x
- **Database**: MySQL 8.x
- **Frontend**: Thymeleaf, HTML5, CSS3
- **Build Tool**: Maven
- **Java Version**: 17+

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- MySQL 8.x
- Maven 3.6+

### Setup Instructions

1. **Clone and navigate to project**
   ```bash
   cd SymptomTriager
   ```

2. **Configure MySQL Database**
   - Create a MySQL database named `symptom_triager_db`
   - Update `src/main/resources/application.properties` with your MySQL credentials:
   ```properties
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Web Interface: http://localhost:8080
   - API Base URL: http://localhost:8080/api

## 📋 API Endpoints

### Users
- `POST /api/users` - Add new user
- `GET /api/users` - View all users
- `GET /api/users/{id}` - Get user by ID

### Symptoms
- `POST /api/symptoms` - Add new symptom
- `GET /api/symptoms` - View all symptoms
- `GET /api/symptoms/{id}` - Get symptom by ID

### Conditions
- `POST /api/conditions` - Add new condition
- `GET /api/conditions` - View all conditions
- `GET /api/conditions/{id}` - Get condition by ID

### Mappings
- `POST /api/mapping` - Map symptom to condition
- `GET /api/mapping` - View all mappings

### Submissions
- `POST /api/submissions` - Submit symptoms for triage
- `GET /api/submissions/user/{id}` - View user submissions
- `GET /api/submissions` - View all submissions

### Reports
- `GET /api/reports/popularsymptoms` - Popular symptoms report
- `GET /api/reports/commonconditions` - Common conditions report

## 🧪 Sample API Usage

### Submit Symptoms for Triage
```bash
curl -X POST http://localhost:8080/api/submissions \
  -H "Content-Type: application/json" \
  -d '{
    "symptoms": ["fever", "cough", "headache"],
    "userId": 1
  }'
```

### Add New Symptom
```bash
curl -X POST http://localhost:8080/api/symptoms \
  -H "Content-Type: application/json" \
  -d '{
    "name": "dizziness",
    "description": "Feeling of unsteadiness or vertigo"
  }'
```

### Add New Condition
```bash
curl -X POST http://localhost:8080/api/conditions \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Vertigo",
    "description": "Inner ear disorder causing dizziness",
    "severity": "Moderate"
  }'
```

## 🗄️ Database Schema

### Tables
- **users**: User information and registration
- **symptoms**: Available symptoms for assessment
- **medical_conditions**: Possible medical conditions
- **symptom_condition_mapping**: Many-to-many relationship between symptoms and conditions
- **user_submissions**: Track user symptom submissions and results

## 🎨 Web Interface

- **Submit Page** (`/submit`): Enter symptoms for assessment
- **Result Page** (`/result`): View triage results and recommendations

## ⚠️ Important Disclaimers

- This is an educational/demonstration system only
- Not intended for actual medical diagnosis
- Always consult qualified healthcare professionals
- Seek immediate medical attention for emergencies

## 🔧 Development

### Project Structure
```
src/main/java/com/symptomtriager/SymptomTriager/
├── controller/          # REST and Web controllers
├── model/              # JPA entities
├── repository/         # Data access layer
├── service/           # Business logic
├── DataInitializer.java # Sample data setup
└── SymptomTriagerApplication.java # Main application class
```

### Sample Data
The application automatically initializes with sample symptoms, conditions, and mappings including:
- Common Cold (fever, cough, runny nose, sore throat)
- Influenza (fever, cough, fatigue, headache)
- Migraine (headache, nausea)
- Heart conditions (chest pain - urgent care)

## 📊 Built-in Triage Logic

The system includes basic triage rules:
- **Fever + Cough** → Common Cold or Flu
- **Headache + Nausea** → Migraine
- **Chest Pain** → Urgent medical attention required
- **Unknown symptoms** → General consultation recommended

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## 📄 License

This project is for educational purposes. Please ensure compliance with healthcare regulations in your jurisdiction before any production use.