# GP20 World Database App

**SET09803 DevOps Coursework: Population Information System**

[![Release](https://img.shields.io/github/v/release/40858605/GP20?include_prereleases)](https://github.com/40858605/GP20/releases)
[![Master Status](https://img.shields.io/github/actions/workflow/status/40858605/GP20/main.yml?branch=master&label=master%20status)](https://github.com/40858605/GP20/actions/workflows/main.yml?query=branch%3Amaster)
[![Develop Status](https://img.shields.io/github/actions/workflow/status/40858605/GP20/main.yml?branch=develop&label=develop%20status)](https://github.com/40858605/GP20/actions/workflows/main.yml?query=branch%3Adevelop)
[![Code Coverage](https://codecov.io/gh/40858605/GP20/branch/master/graph/badge.svg)](https://codecov.io/gh/40858605/GP20)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE)

---

## 1. Project Overview

This project is a population reporting application developed in Java as part of a Scrum team for the SET09803 DevOps module. The application connects to a MySQL database to execute queries and generate structured population reports covering global countries, continental populations, district/country cities, and capital cities.

---

## 2. Getting Started / Build Instructions

### Prerequisites
- **Java Development Kit (JDK):** Version 17 or higher
- **Apache Maven:** Version 3.8 or higher
- **Docker & Docker Compose:** For application deployment with containers and MySQL database hosting

### Build & Execution Commands
- **Build application executable with Maven:** `mvn clean package`
- **Run standalone JAR file:** `java -jar target/app-1.0-SNAPSHOT-jar-with-dependencies.jar`
- **Build Docker Image:** `docker build -t gp20-app .`
- **Launch database and application stack with Docker Compose:** `docker-compose up --build`

---

## 3. Project Management & Planning

- **Kanban Board:** We used a GitHub Projects Kanban board to track user story progress through the backlog, perform status checks, and conduct code reviews.
- **Backlog & Issues:** System requirements are mapped directly to GitHub Issues tagged with specific labels, estimations, and assignee allocations across different Sprints.

---

## 4. System Architecture & Use Cases

- **Requirements Gathering:** Initial customer requirements were gathered and formalized into structured user stories with explicit acceptance criteria.
- **Use Case Documentation:** Complete use case specifications, descriptions, and use case diagrams are available in the repository branch [`feature/documents-fix-write`].

---

## 5. Branching Strategy & CI/CD Pipeline

- **GitFlow Workflow:**
    - `master`: Production-ready release code.
    - `develop`: Active integration branch for feature merges.
    - `feature/*`: Dedicated topic branches for individual work and issues (e.g., `feature/country-reports`).
- **CI/CD via GitHub Actions:** Automated GitHub Workflows trigger on pushes and pull requests to validate code compilation, run automated integration tests, assemble self-contained JAR artifacts, and publish Docker containers.

---

## 6. Requirements Met Summary

**10 out of 32 requirements have been implemented for this release phase of the first sprint, which is 31.25%.**

## Requirements Traceability Matrix

## Requirements Traceability Matrix

## Requirements Traceability Matrix


| ID | Issue # | Name of Requirement | Met | Screenshot / Evidence |
| :---: | :---: | :--- | :---: | :---: |
| I01 | #3 | All the countries in the world organised by population. | Yes | ![Issue 1.1](./assets/Issue1.1.jpg) |
| I02 | #4 | All the countries in a continent organised by population. | Yes | ![Issue 1.2](./assets/Issue1.2.jpg) |
| I03 | #5 | All the countries in a region organised by population. | Yes | ![Issue 1.3](./assets/Issue1.3.jpg) |
| I04 | #6 | Urban and rural population breakdown for each continent. | Yes | ![Issue 4.1](./assets/Issue4.1.jpg) |
| I05 | #7 | Urban and rural population breakdown for each region. | Yes | ![Issue 4.2](./assets/Issue4.2.jpg) |
| I06 | #8 | Urban and rural population breakdown for each country. | Yes | ![Issue 4.3](./assets/Issue4.3.jpg) |
| I07 | #9 | Top N populated countries in the world. | Yes | ![Issue 1.4](./assets/Issue1.4.jpg) |
| I08 | #10 | Top N populated countries in a continent. | Yes | ![Issue 1.5](./assets/Issue1.5.jpg) |
| I09 | #11 | Top N populated countries in a region. | Yes | ![Issue 1.6](./assets/Issue1.6.jpg) |
| I10 | #12 | All the cities in the world organised by population. | Yes | ![Issue 2.1](./assets/Issue2.1.jpg) |
| I11 | #13 | All the cities in a continent organised by population. | Yes | ![Issue 2.2](./assets/Issue2.2.jpg) |
| I12 | #14 | All the cities in a region organised by population. | Yes | ![Issue 2.3](./assets/Issue2.3.jpg) |
| I13 | #15 | All the cities in a country organised by population. | Yes | ![Issue 2.4](./assets/Issue2.4.jpg) |
| I14 | #16 | All the cities in a district organised by population. | Yes | ![Issue 2.5](./assets/Issue2.5.jpg) |
| I15 | #17 | Top N populated cities in the world. | Yes | ![Issue 2.6](./assets/Issue2.6.jpg) |
| I16 | #18 | Top N populated cities in a continent. | Yes | ![Issue 2.7](./assets/Issue2.7.jpg) |
| I17 | #19 | Top N populated cities in a region. | Yes | ![Issue 2.8](./assets/Issue2.8.jpg) |
| I18 | #20 | Top N populated cities in a country. | Yes | ![Issue 2.9](./assets/Issue2.9.jpg) |
| I19 | #21 | Top N populated cities in a district. | Yes | ![Issue 2.10](./assets/Issue2.10.jpg) |
| I20 | #22 | All the capital cities in the world organised by population. | Yes | ![Issue 3.1](./assets/Issue3.1.jpg) |
| I21 | #23 | All the capital cities in a continent organised by population. | Yes | ![Issue 3.2](./assets/Issue3.2.jpg) |
| I22 | #24 | All the capital cities in a region organised by population. | Yes | ![Issue 3.3](./assets/Issue3.3.jpg) |
| I23 | #25 | Top N populated capital cities in the world. | Yes | ![Issue 3.4](./assets/Issue3.4.jpg) |
| I24 | #26 | Top N populated capital cities in a continent. | Yes | ![Issue 3.5](./assets/Issue3.5.jpg) |
| I25 | #27 | Top N populated capital cities in a region. | Yes | ![Issue 3.6](./assets/Issue3.6.jpg) |
| I26 | #28 | Total population of the world. | Yes | ![Issue 4.4](./assets/Issue4.4.jpg) |
| I27 | #29 | Total population of a continent. | Yes | ![Issue 4.5](./assets/Issue4.5.jpg) |
| I28 | #30 | Total population of a region. | Yes | ![Issue 4.6](./assets/Issue4.6.jpg) |
| I29 | #31 | Total population of a country. | Yes | ![Issue 4.7](./assets/Issue4.7.jpg) |
| I30 | #32 | Total population of a district. | Yes | ![Issue 4.8](./assets/Issue4.8.jpg) |
| I31 | #33 | Total population of a city. | Yes | ![Issue 4.9](./assets/Issue4.9.jpg) |
| I32 | #34 | Major global languages (Chinese, English, Hindi, Spanish and Arabic) with total speaker populations. | Yes | ![Issue 5](./assets/Issue5.jpg) |
