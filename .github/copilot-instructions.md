# AI Agent Instructions for Fantastic-Waddle

This document provides essential knowledge for AI agents working in this codebase. This is a web-based polling application that allows users to create, participate in, and manage polls.

## Project Overview

This is a web application for creating and managing polls with the following core features:
- Poll creation and management
- User authentication and authorization
- Administrative functions

## Key Architecture Components

### Technology Stack
- **Backend**: Java with Spring Boot
- **Java**: Java 21 should be used
- **Frontend**: HTML, CSS, JavaScript (with Thymeleaf for server-side rendering)
- **Database**: PostgreSQL
- **Build Tool**: Gradle
- **Containerization**: Docker
- **Development Environment**: VS Code with Dev Containers
- **Version Control**: Git with GitHub

### Domain Model

The application has three main domain entities:
1. **Polls**
   - Title
   - Answer options (minimum 2)
   - Anonymous flag
   - End date/time
   - Status (open/closed)
2. **Users**
   - Username
   - Email
   - Password (hashed)
   - Role (user/admin)
3. **Votes**
   - Poll reference
   - User reference (if not anonymous)
   - Selected option

### Security Requirements

- All connections must use HTTPS
- Passwords must be hashed in the database
- Authentication required for most operations
- Role-based access control (RBAC) for administrative functions

### User Interface

- The application requires a responsive web interface that works on both desktop and mobile devices.
- Use Model View Controller (MVC) architecture for the frontend
- Use Thymeleaf for server-side rendering of HTML templates
   - Take this article as inspiration: https://www.informatik-aktuell.de/entwicklung/programmiersprachen/stand-der-technik-fuer-ssr-in-spring-boot.html


## Development Workflow

### Project Setup

This is a dev container-based project. Use VS Code's Remote - Containers extension to open the project in the container.

### Database Development
- Use Flyway for database migrations
- Use PostgreSQL for local development and testing
- Database connection details are configured in `application.properties`

### Key Files and Directories

- `requirements.md`: Contains detailed functional and non-functional requirements in German
- `.devcontainer/`: Contains dev container configuration
- `README.md`: Basic project information

## Critical Patterns and Conventions

### Authorization Rules

1. **Poll Management**
   - Only poll creators can delete/close their own polls (while open)
   - Administrators can delete/close any poll
   - Users can only vote once per poll

2. **User Management**
   - Email addresses must be unique
   - Only administrators can block user accounts

### Data Flow Patterns

- Poll results are only visible after the poll is closed
- For anonymous polls, participant names are never exposed
- Poll results show percentage distribution of votes per option

## Integration Points

- Database integration for persistent storage
- Email validation service for user registration
- Authentication service for user login

Please maintain these patterns when implementing new features or making changes to the codebase.
