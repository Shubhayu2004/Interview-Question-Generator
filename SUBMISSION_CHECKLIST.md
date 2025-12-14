# Submission Checklist

## Required Items

### ✅ 1. End-to-End Video Demo
- [ ] Record video (5-10 minutes recommended)
- [ ] Explain the problem you're solving
- [ ] Demonstrate how your solution works
- [ ] Walkthrough of key features:
  - [ ] Form input and question generation
  - [ ] Display of questions in card layout
  - [ ] Copy functionality
  - [ ] Download functionality (text and JSON)
  - [ ] Optional: Database persistence
- [ ] Show architecture diagram
- [ ] Explain technical highlights (dynamic prompts, temperature control)

**Reference**: See `VIDEO_DEMO_SCRIPT.md` for detailed script

### ✅ 2. GitHub Repository
- [ ] Create GitHub repository
- [ ] Push all source code
- [ ] Include README.md with:
  - [ ] Project description
  - [ ] Clear setup instructions
  - [ ] Prerequisites
  - [ ] Step-by-step run instructions
  - [ ] API documentation
  - [ ] Troubleshooting section
- [ ] Include ARCHITECTURE.md with:
  - [ ] Architecture diagrams
  - [ ] Component descriptions
  - [ ] Technology stack
  - [ ] Data flow diagrams
- [ ] Ensure .env files are in .gitignore (security)
- [ ] Add LICENSE file (MIT recommended)

### ✅ 3. Architecture Diagram
- [ ] Create architecture diagram showing:
  - [ ] Overall system design
  - [ ] Frontend (React)
  - [ ] Backend (Spring Boot)
  - [ ] Database (PostgreSQL)
  - [ ] External services (OpenAI API)
  - [ ] Data flow between components
- [ ] Export as PDF, PNG, or JPG
- [ ] Include in repository or submission

**Reference**: See `ARCHITECTURE.md` for Mermaid diagrams (you can export these)

## Evaluation Criteria Coverage

### ✅ Dynamic Prompt Construction
- [ ] Code demonstrates dynamic prompt building based on user inputs
- [ ] Video explains how prompts are constructed
- [ ] Architecture diagram shows prompt flow

**Files to highlight**:
- `backend/src/main/java/com/example/demo/service/OpenAIService.java` (buildPrompt method)

### ✅ Variety and Relevance of Questions
- [ ] Generated questions show variety
- [ ] Questions are relevant to input parameters
- [ ] Video demonstrates different inputs producing different questions

### ✅ Controlled Creativity (Temperature Settings)
- [ ] Temperature is set to 0.7 (or documented value)
- [ ] Code shows temperature configuration
- [ ] Video or documentation explains temperature choice

**Files to highlight**:
- `backend/src/main/java/com/example/demo/service/OpenAIService.java` (temperature: 0.7)

### ✅ User-Friendly Interface
- [ ] Modern, responsive UI
- [ ] Card-based layout for questions
- [ ] Copy and download functionality
- [ ] Clear error messages
- [ ] Loading states
- [ ] Video demonstrates UI features

## Files to Include

### Backend
- [ ] All Java source files
- [ ] pom.xml
- [ ] application.properties (with placeholder values)
- [ ] .gitignore (including .env)

### Frontend
- [ ] All React components
- [ ] package.json
- [ ] src/ directory with all files
- [ ] .gitignore

### Documentation
- [ ] README.md
- [ ] ARCHITECTURE.md
- [ ] VIDEO_DEMO_SCRIPT.md (optional but helpful)

## Pre-Submission Testing

- [ ] Application builds without errors
- [ ] Backend starts successfully
- [ ] Frontend connects to backend
- [ ] Database connection works
- [ ] OpenAI API integration works
- [ ] Questions are generated correctly
- [ ] Copy functionality works
- [ ] Download functionality works
- [ ] Error handling displays properly
- [ ] README instructions are accurate

## Final Checks

- [ ] All code is committed to GitHub
- [ ] README is complete and accurate
- [ ] Architecture diagram is created and exported
- [ ] Video demo is recorded and uploaded
- [ ] GitHub repository link is ready to share
- [ ] All sensitive information (API keys, passwords) are removed or in .env/.gitignore

## Submission Format

1. **Video**: Upload to YouTube, Google Drive, or similar. Provide shareable link.
2. **GitHub Repository**: Public repository with all code and documentation.
3. **Architecture Diagram**: PDF/PNG/JPG file (can be in repository or separate upload).


