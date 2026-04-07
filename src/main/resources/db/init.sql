-- Enable pgvector extension
CREATE EXTENSION IF NOT EXISTS vector;

-- Enable full-text search (built-in, no extension needed)
-- This init script runs on first container start
