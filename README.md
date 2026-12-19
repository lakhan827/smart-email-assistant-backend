# Smart Email Assistant

A full-stack AI-powered application that generates professional email replies based on the original email content and selected tone.

## About the Project

Smart Email Assistant helps users create clear and professional email replies using Artificial Intelligence. Users can paste an email, select a preferred tone, and generate a suitable reply.

## Features

- Generate AI-powered email replies.
- Select from four tones: Professional, Friendly, Formal and Casual.
- Validate email content and selected tone.
- Copy generated replies to the clipboard.
- Simple and responsive user interface.
- Backend integration with Google Gemini.

## Technologies Used

**Frontend**
- React.js
- JavaScript
- CSS
- Vite

**Backend**
- Java
- Spring Boot
- Spring AI
- Maven
- Google Gemini API

## Project Structure

- `email-writer-sb` – Spring Boot backend.
- `email-writer-frontend` – React frontend.

## API Endpoint

**POST** `/api/email/generate`

Example request:

```json
{
  "emailContent": "Hello, please share the project update.",
  "tone": "Professional"
}
```

## Setup Instructions

### Backend

1. Open the backend project in IntelliJ IDEA.
2. Configure the `GEMINI_API_KEY` environment variable with your Google Gemini API key.
3. Run `EmailWriterSbApplication.java`.
4. Backend runs on `http://localhost:8080`.

### Frontend

1. Open the frontend project in the terminal.
2. Install dependencies:

```bash
npm install
```

3. Start the development server:

```bash
npm run dev
```

4. Open `http://localhost:5173` in your browser.

## Future Improvements

- Improve email generation accuracy.
- Add user authentication.
- Add email history management.
- Deploy the application online.

## Author

Developed as a Java Full Stack Development project using Spring Boot, React and AI integration.

## Frontend Repository

[Smart Email Assistant Frontend](https://github.com/lakhan827/smart-email-assistant-frontend)