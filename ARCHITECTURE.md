# Architecture Diagram

## System Architecture

```mermaid
graph TB
    subgraph "Frontend Layer"
        A[React App<br/>Port 5173] --> B[QuestionForm Component]
        B --> C[QuestionCard Component]
        C --> D[QuestionList Component]
    end
    
    subgraph "Backend API Layer"
        E[Spring Boot REST API<br/>Port 8080] --> F[QuestionController]
        F --> G[QuestionGenerationService]
        G --> H[OpenAIService]
    end
    
    subgraph "External Services"
        I[OpenAI GPT-3.5 API<br/>Question Generation]
    end
    
    subgraph "Data Layer"
        J[(PostgreSQL Database<br/>interview_questions)]
        K[QuestionGeneration Entity]
        K --> J
    end
    
    A -->|HTTP POST /api/questions/generate| E
    G -->|HTTP POST /v1/chat/completions| I
    I -->|JSON Response| H
    G -->|Save to DB| K
    
    style A fill:#61dafb
    style E fill:#6db33f
    style I fill:#00a67e
    style J fill:#336791
```

## Component Interaction Flow

```mermaid
sequenceDiagram
    participant U as User
    participant F as React Frontend
    participant C as QuestionController
    participant S as QuestionGenerationService
    participant O as OpenAIService
    participant AI as OpenAI API
    participant DB as PostgreSQL

    U->>F: Fill form (role, topic, difficulty)
    U->>F: Click "Generate Questions"
    F->>C: POST /api/questions/generate
    C->>S: generateAndSaveQuestions()
    S->>O: generateQuestions()
    O->>AI: POST /v1/chat/completions<br/>(with dynamic prompt)
    AI->>O: JSON response with questions
    O->>S: QuestionResponse (5 technical, 3 behavioral)
    S->>DB: Save QuestionGeneration entity
    DB->>S: Saved with ID
    S->>C: QuestionResponse with generationId
    C->>F: 200 OK with questions
    F->>U: Display questions in cards
    U->>F: Copy or Download questions
```

## Technology Stack

### Frontend
- **React 19.2** - UI library
- **Vite** - Build tool and dev server
- **Axios** - HTTP client for API calls
- **CSS3** - Styling

### Backend
- **Spring Boot 4.0** - Java framework
- **Spring Data JPA** - Database abstraction
- **Spring WebFlux** - Reactive HTTP client
- **PostgreSQL Driver** - Database connectivity
- **Jackson** - JSON processing

### Database
- **PostgreSQL 13+** - Relational database
- **Hibernate** - ORM framework

### External Services
- **OpenAI GPT-3.5-turbo API** - Question generation via LLM

## Data Flow

1. **User Input** → React form collects: role, topic, difficulty, includeAnswers
2. **API Request** → Frontend sends POST request to backend
3. **Prompt Construction** → Backend dynamically builds prompt based on inputs
4. **OpenAI Call** → Backend calls OpenAI API with constructed prompt (temperature: 0.7)
5. **Response Parsing** → Backend extracts and structures 5 technical + 3 behavioral questions
6. **Database Storage** → Questions saved to PostgreSQL with metadata
7. **API Response** → Backend returns structured JSON response
8. **UI Display** → Frontend renders questions in card layout with copy/download options

## Key Design Decisions

1. **Dynamic Prompt Construction**: Prompts are built dynamically to ensure variety and relevance
2. **Temperature Setting (0.7)**: Balanced creativity - not too generic, not too creative
3. **Database Persistence**: All generated questions are saved for history/tracking
4. **JSONB Storage**: Questions stored as JSONB in PostgreSQL for flexible querying
5. **CORS Configuration**: Explicitly configured for frontend-backend communication
6. **Error Handling**: Comprehensive error handling at service and controller layers
7. **Card-Based UI**: Modern, responsive design for better UX


