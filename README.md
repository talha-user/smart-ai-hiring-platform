# AI Smart Hiring Platform

An AI-powered hiring system that automates resume screening, generates adaptive interviews, evaluates candidates objectively, and produces explainable hiring decisions.

---

## 🚀 Problem Statement

Traditional hiring processes rely heavily on keyword-based resume screening and generic interviews. This leads to:
- Biased shortlisting
- Poor skill-gap identification
- Inefficient interviews
- Lack of transparency in hiring decisions
- No feedback for rejected candidates

---

## 💡 Solution Overview

This project introduces an **AI Smart Hiring Platform** that evaluates candidates end-to-end using a combination of deterministic logic and AI intelligence.

The system:
- Understands resumes using LLMs
- Matches skills semantically (not just keywords)
- Generates adaptive interview questions based on skill gaps
- Evaluates candidate answers using AI
- Produces transparent, explainable hiring decisions
- Provides improvement roadmaps for rejected candidates

---

## ✨ Key Features

- **Resume Parsing & Skill Extraction** using LLMs
- **Semantic Skill Matching** (exact + normalized + embedding-based)
- **Adaptive Interview Generation**
    - Gap-based
    - Mixed (gap + depth)
    - Depth-based (for 100% match)
- **AI-Based Answer Evaluation**
    - Per-question scoring
    - Feedback generation
- **Explainable Final Hiring Decision**
    - Weighted resume + interview scoring
- **Candidate Improvement Roadmap**
    - Generated only for HOLD / REJECT outcomes
- **One-Click Demo Flow API**
    - Runs the complete hiring pipeline end-to-end

---

## 🧠 AI Usage Philosophy

AI is used where **uncertainty and judgment** are required:
- Resume understanding
- Interview question generation
- Answer evaluation
- Feedback and roadmap generation

Deterministic logic is used where **explainability and control** are critical:
- Skill categorization
- Match percentage calculation
- Final hiring decision

This ensures the system is **transparent, auditable, and fair**.

---

## 🏗️ Architecture Flow

Resume Upload
↓
Skill Matching (Exact + Semantic)
↓
Interview Strategy Selection
↓
AI Interview Generation
↓
AI Answer Evaluation
↓
Final Hiring Decision
↓
Recruiter Summary + Improvement Roadmap

---

## 🧪 Demo (One-Click End-to-End Flow)

### Demo Flow API

POST /api/hiring/demo-flow

This API:
1. Generates an interview
2. Simulates candidate answers using AI
3. Evaluates answers using AI
4. Produces a final hiring decision
5. Returns recruiter summary and improvement roadmap (if applicable)

### Sample Request

```json
{
  "resumeId": "uuid",
  "jobRoleId": "uuid",
  "userId": "uuid"
} 
```

### Sample Response

```json
{
  "interviewId": "uuid",
  "decision": "SHORTLIST",
  "confidence": "HIGH",
  "overallScore": 82.4,
  "recruiterSummary": "Candidate demonstrates strong backend fundamentals and good system design understanding.",
  "improvementPlan": null
}
```
🛠️ Tech Stack

- Backend: Spring Boot
- AI: Spring AI (LLM + Embeddings)
- Database: PostgreSQL
- ORM: Hibernate
- Data Storage: JSON / JSONB
- API Style: REST

▶️ How to Run

- Clone the repository
- Configure application.yml with database and AI credentials
- Run the Spring Boot application
- Use Postman / Swagger to call the demo API

📌 Future Enhancements

- Multi-candidate comparison
- Interview difficulty tuning by experience level
- Recruiter dashboard
- Skill confidence analytics

👨‍💻 Author

- Built as part of an AI Smart Hiring hackathon to demonstrate how AI can be used 
- responsibly to improve hiring efficiency and candidate experience.
