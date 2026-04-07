# ClinicalAssist

**Multi-Agent Clinical Decision Support System**

A production-grade Java AI system built with Spring AI, LangChain4j, HAPI FHIR, and pgvector.
Ingests synthetic FHIR patient records, runs hybrid RAG over them, and exposes three specialized
AI agents (Triage, Drug Interaction, Discharge Summary) orchestrated by a master agent.

---

## Architecture

```mermaid
graph TD
    A[FHIR Patient Records] --> B[FhirDocumentLoader]
    B --> C[ClinicalTextChunker]
    C --> D[EmbeddingClient]
    D --> E[(pgvector)]
    F[REST API Request] --> G[ClinicalOrchestratorAgent]
    G --> H[TriageAgent]
    G --> I[DrugInteractionAgent]
    G --> J[DischargeSummaryAgent]
    H --> K[ClinicalRagService]
    I --> K
    J --> K
    K --> E
    K --> L[LLM - OpenAI GPT-4o]
    G --> M[AgentExecutionTrace + Final Response]
```

> _Architecture diagram will be expanded as the project builds out over Days 1–14._

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Framework | Spring Boot 3.3 |
| AI (framework 1) | Spring AI |
| AI (framework 2) | LangChain4j |
| Vector Store | pgvector (PostgreSQL) |
| Healthcare Data | HAPI FHIR R4 |
| LLM | OpenAI GPT-4o |
| API Docs | Swagger UI / SpringDoc |
| Containerisation | Docker Compose |
| Tests | JUnit 5 + Testcontainers |

---

## Quick Start

```bash
# 1. Clone and set your OpenAI API key
export OPENAI_API_KEY=sk-...

# 2. Start the full stack (PostgreSQL with pgvector + app)
docker compose up

# 3. Open Swagger UI
open http://localhost:8080/swagger-ui.html
```

---

## Project Structure

```
src/main/java/com/clinicalassist/
├── agent/       # TriageAgent, DrugInteractionAgent, DischargeSummaryAgent, Orchestrator
├── rag/         # ClinicalRagService, HybridSearchService, QueryEnhancer
├── fhir/        # FhirPatientService, FhirDocumentLoader, ClinicalTextChunker
├── api/         # REST controllers
└── config/      # Spring AI, LangChain4j, pgvector configuration
```

---

## Status

Building in public — Day 1 of 14. Follow the commit history to see the system evolve.
"# clinicalassist" 
