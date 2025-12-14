# Video Demo Script

## Suggested Video Structure (5-10 minutes)

### 1. Introduction (30 seconds)
- **Greeting**: "Hi, I'm [Your Name], and today I'll be demonstrating the Interview Question Generator."
- **Problem Statement**: "HR managers and interviewers spend significant time curating interview questions. This application automates question generation, saving time while ensuring comprehensive coverage."

### 2. Architecture Overview (1-2 minutes)
- Show the architecture diagram
- Explain the tech stack:
  - Frontend: React with Vite
  - Backend: Spring Boot REST API
  - Database: PostgreSQL for persistence
  - External Service: OpenAI GPT-3.5-turbo API
- Briefly explain the flow: User input → Backend → OpenAI → Database → Response

### 3. Setup & Configuration (1 minute)
- Show the project structure
- Mention key files:
  - `.env` file for OpenAI API key
  - `application.properties` for database configuration
- Briefly explain prerequisites (PostgreSQL, Node.js, Java)

### 4. Live Demo - Key Features (3-5 minutes)

#### Feature 1: Basic Question Generation
- Open the application in browser
- Fill in the form:
  - Role: "Software Engineer"
  - Topic: "Java"
  - Difficulty: "Medium"
  - Include answers: unchecked (show without answers first)
- Click "Generate Questions"
- Show the loading state
- Display the generated questions in card layout
- Point out: 5 technical questions and 3 behavioral questions

#### Feature 2: Questions with Answers
- Generate again with the same inputs but check "Include sample answers"
- Show the generated questions with answers
- Demonstrate the "Show Answer" / "Hide Answer" toggle

#### Feature 3: Copy Functionality
- Click "Copy" on a question card
- Show that it copies to clipboard
- Explain it copies both question and answer (if available)

#### Feature 4: Download Functionality
- Show the "Download Text" button
- Download and open the file to show the formatted text
- Show the "Download JSON" button
- Open the JSON file to show structured data

#### Feature 5: Different Inputs
- Generate questions for a different role/topic:
  - Role: "Data Scientist"
  - Topic: "Machine Learning"
  - Difficulty: "Hard"
- Show variety in generated questions

#### Feature 6: Database Persistence
- Open database (optional, if you want to show):
  - Show the `question_generation` table
  - Show saved records with metadata (role, topic, difficulty, timestamp)

### 5. Technical Highlights (1-2 minutes)

#### Dynamic Prompt Construction
- Show the backend code (OpenAIService.java)
- Highlight how the prompt is dynamically built:
  ```java
  prompt.append("Generate 5 technical interview questions for a ")
        .append(role)
        .append(" position focusing on ")
        .append(topic)
        .append(" at ")
        .append(difficulty)
        .append(" level.");
  ```
- Explain how this ensures relevance and variety

#### Temperature Control
- Show where temperature is set (0.7)
- Explain why: "Balanced creativity - not too generic, not too creative"
- Mention this ensures variety while maintaining relevance

#### Error Handling
- Show what happens with invalid inputs
- Show error messages
- Explain graceful error handling

### 6. Code Walkthrough (Optional, 1-2 minutes)
- Show key files:
  - `QuestionController.java` - REST endpoint
  - `OpenAIService.java` - OpenAI integration and prompt construction
  - `QuestionForm.jsx` - Frontend form component
  - `QuestionCard.jsx` - Question display component

### 7. Conclusion (30 seconds)
- Summarize key features:
  - Automated question generation
  - Dynamic prompt construction
  - Database persistence
  - User-friendly interface
- Mention the evaluation criteria covered:
  - Dynamic prompt construction ✓
  - Variety and relevance ✓
  - Controlled creativity (temperature) ✓
  - User-friendly interface ✓

## Tips for Recording

1. **Screen Recording**: Use OBS Studio, Loom, or QuickTime (Mac)
2. **Audio**: Use a good microphone, test audio levels
3. **Resolution**: Record at least 1080p
4. **Preparation**: 
   - Test the application beforehand
   - Have sample inputs ready
   - Prepare your database connection (if showing)
5. **Pacing**: Speak clearly and don't rush
6. **Focus**: 
   - Keep the cursor visible but not distracting
   - Highlight important parts with cursor movement
   - Zoom in on code if showing detailed implementation
7. **Background**: Clean desktop, close unnecessary applications

## Key Points to Emphasize

1. **Problem Solving**: Automates manual work, saves time
2. **Dynamic Prompt Construction**: Not hardcoded, adapts to user input
3. **Controlled Creativity**: Temperature setting balances variety and relevance
4. **Complete Solution**: Full-stack with persistence, not just a demo
5. **Production Ready**: Error handling, validation, modern UI

## Sample Dialogue Points

- "The application uses dynamic prompt construction, meaning the prompt sent to OpenAI is built based on the user's specific inputs - role, topic, and difficulty level."

- "Notice how the questions are varied and relevant to the specific role and topic. This is achieved through careful prompt engineering and a temperature setting of 0.7, which balances creativity with relevance."

- "All generated questions are persisted to the database, allowing for history tracking and future reference."

- "The UI is designed with a modern card-based layout, making it easy to read, copy, or download questions."


