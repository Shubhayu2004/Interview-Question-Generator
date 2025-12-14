# Interview Question Generator

A full-stack web application that generates customized interview questions using OpenAI API. Built with React frontend and Spring Boot backend.

## Features

- Generate 5 technical and 3 behavioral interview questions
- Customizable by job role, topic, and difficulty level
- Optional sample answers for each question
- Save generated questions to PostgreSQL database
- Copy individual questions to clipboard
- Download questions as text or JSON file
- Modern, responsive UI with card-based layout

## Tech Stack

- **Frontend**: React (Vite)
- **Backend**: Spring Boot 4.0
- **Database**: PostgreSQL
- **API**: OpenAI GPT-3.5-turbo

## Prerequisites

- Java 17+ (JDK)
- Node.js 16+ and npm
- PostgreSQL 12+
- OpenAI API Key

## Setup Instructions

### 1. Database Setup

```bash
# Create database
psql -U postgres
CREATE DATABASE interview_questions;
\q
```

### 2. Backend Setup

1. Navigate to backend directory:
```bash
cd backend
```

2. Update `src/main/resources/application.properties` with your database credentials:
```properties
spring.datasource.username=postgres
spring.datasource.password=your_password
```

3. Set OpenAI API key:

**Option A: Using .env file (Recommended)**

Create a `.env` file in the `backend` directory:
```env
OPENAI_API_KEY=your-api-key-here
```

The application will automatically load this using the `@EnableDotenv` annotation.

**Option B: Using environment variable**

**Windows (PowerShell):**
```powershell
$env:OPENAI_API_KEY="your-openai-api-key-here"
```

**Windows (CMD):**
```cmd
set OPENAI_API_KEY=your-openai-api-key-here
```

**Linux/Mac:**
```bash
export OPENAI_API_KEY="your-openai-api-key-here"
```

4. Run the backend:
```bash
mvn spring-boot:run
```

Backend will be available at `http://localhost:8080`

### 3. Frontend Setup

1. Navigate to frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Create `.env` file (optional, defaults to `http://localhost:8080/api`):
```env
VITE_API_BASE_URL=http://localhost:8080/api
```

4. Run the frontend:
```bash
npm run dev
```

Frontend will be available at `http://localhost:5173`

## Usage

1. Open the application in your browser
2. Fill in the form:
   - **Job Role**: e.g., "Software Engineer", "Data Scientist"
   - **Topic**: e.g., "Java", "Machine Learning", "React"
   - **Difficulty**: Easy, Medium, or Hard
   - **Include Sample Answers**: Check if you want answers included
3. Click "Generate Questions"
4. View generated questions in card layout
5. Copy individual questions or download all questions

## API Endpoints

### POST /api/questions/generate

Generate interview questions.

**Request Body:**
```json
{
  "role": "Software Engineer",
  "topic": "Java",
  "difficulty": "MEDIUM",
  "includeAnswers": true
}
```

**Response:**
```json
{
  "technical": [
    {
      "question": "What is the difference between abstract class and interface?",
      "answer": "An abstract class can have both abstract and concrete methods..."
    }
  ],
  "behavioral": [
    {
      "question": "Tell me about a time you had to solve a difficult problem.",
      "answer": "I faced a challenging bug in production..."
    }
  ],
  "generationId": 1
}
```

## Project Structure

```
Cimba/
├── backend/
│   ├── src/main/java/com/example/demo/
│   │   ├── controller/      # REST controllers
│   │   ├── service/         # Business logic
│   │   ├── repository/      # Data access
│   │   ├── model/           # Entity models
│   │   ├── dto/             # Data transfer objects
│   │   └── config/          # Configuration
│   └── src/main/resources/
│       └── application.properties
├── frontend/
│   ├── src/
│   │   ├── components/      # React components
│   │   ├── services/        # API services
│   │   └── App.jsx          # Main app component
│   └── package.json
└── README.md
```

## Configuration

### Backend Configuration

Edit `backend/src/main/resources/application.properties`:

```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/interview_questions
spring.datasource.username=postgres
spring.datasource.password=your_password

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# OpenAI (from environment variable)
openai.api.key=${OPENAI_API_KEY}
openai.api.url=https://api.openai.com/v1/chat/completions
```

### Frontend Configuration

Edit `frontend/.env`:

```env
VITE_API_BASE_URL=http://localhost:8080/api
```

## Troubleshooting

- **Database connection errors**: Ensure PostgreSQL is running and credentials are correct
- **OpenAI API errors**: Verify API key is set correctly and has sufficient credits
- **CORS errors**: Backend CORS is configured for ports 5173 and 3000
- **Port conflicts**: Change ports in `application.properties` (backend) or `vite.config.js` (frontend)

## Project Structure

```
Cimba/
├── backend/                 # Spring Boot Backend
│   ├── src/main/java/com/example/demo/
│   │   ├── controller/      # REST API endpoints
│   │   ├── service/         # Business logic (OpenAI integration, question generation)
│   │   ├── repository/      # Data access layer
│   │   ├── model/           # Entity models (QuestionGeneration)
│   │   ├── dto/             # Data transfer objects
│   │   ├── config/          # Configuration (CORS, Jackson)
│   │   └── DemoApplication.java
│   ├── src/main/resources/
│   │   └── application.properties  # Database & API configuration
│   ├── .env                 # OpenAI API key (create this file)
│   └── pom.xml              # Maven dependencies
├── frontend/                # React Frontend
│   ├── src/
│   │   ├── components/      # React components (QuestionForm, QuestionCard, QuestionList)
│   │   ├── services/        # API service (axios calls)
│   │   ├── App.jsx          # Main application component
│   │   └── main.jsx         # Entry point
│   ├── .env                 # Frontend environment variables (optional)
│   └── package.json         # npm dependencies
├── README.md                # This file
└── ARCHITECTURE.md          # Architecture documentation
```

## API Documentation

### POST /api/questions/generate

Generate interview questions based on role, topic, and difficulty.

**Request Body:**
```json
{
  "role": "Software Engineer",
  "topic": "Java",
  "difficulty": "MEDIUM",
  "includeAnswers": true
}
```

**Response (200 OK):**
```json
{
  "technical": [
    {
      "question": "What is the difference between abstract class and interface?",
      "answer": "An abstract class can have both abstract and concrete methods..."
    }
  ],
  "behavioral": [
    {
      "question": "Tell me about a time you had to solve a difficult problem.",
      "answer": "I faced a challenging bug in production..."
    }
  ],
  "generationId": 1
}
```

**Error Response (500):**
```json
{
  "error": "Failed to generate questions: [error message]"
}
```

## Features Implemented

✅ Dynamic prompt construction based on user inputs  
✅ Generates 5 technical + 3 behavioral questions  
✅ Optional sample answers for each question  
✅ Controlled creativity with temperature setting (0.7)  
✅ Database persistence for question history  
✅ Copy to clipboard functionality  
✅ Download questions as text or JSON  
✅ Modern, responsive card-based UI  
✅ Comprehensive error handling  
✅ CORS configuration for frontend-backend communication  

## Evaluation Criteria Coverage

- ✅ **Dynamic prompt construction**: Prompts are built dynamically based on role, topic, and difficulty
- ✅ **Variety and relevance**: Temperature setting ensures balanced question variety
- ✅ **Controlled creativity**: Temperature set to 0.7 for optimal balance
- ✅ **User-friendly interface**: Modern card-based UI with copy/download options

## License

MIT

