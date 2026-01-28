# Mini Search Engine

A simple full-stack mini search engine built with **Java backend** and **HTML/CSS frontend**.  
It allows users to upload text files, indexes their content using a **HashMap (inverted index)**, and enables searching for keywords across the uploaded documents.

---

## Features

- Upload multiple text documents through a web interface
- Index files using a **HashMap (original logic in `SearchEngine.java`)**
- Search for keywords and display matching files
- Modern, responsive UI for searching and uploading
- Handles CORS for frontend-backend communication

---

## Files

- `SearchServer.java` → Main server handling uploads and searches  
- `SearchEngine.java` → Original standalone HashMap-based search logic  
- `index.html` → Frontend interface  
- `style.css` → Styling for the frontend  
- `docs/` → Folder to store uploaded documents

---

## How to Run

1. **Compile and run the backend server:**

```bash
javac SearchServer.java
java SearchServer 
