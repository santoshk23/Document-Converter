# 📄 Document Converter – Word to PDF

A **production-ready Java 21 + Spring Boot + Gradle** application for converting **Word documents (DOC, DOCX) to PDF** using **LibreOffice in headless mode**.

The project is designed using **SOLID principles** and **enterprise design patterns** (Strategy, Factory, Facade, Template Method) and exposes a clean REST API for document conversion. It is easily extensible to support additional formats in the future.

---

## 🚀 Features

* ✅ Convert Word documents (`.doc`, `.docx`) to PDF via REST API
* ✅ High-fidelity conversion using LibreOffice
* ✅ Java 21 + Spring Boot 3.x + Gradle
* ✅ Supports files up to 10MB (configurable)
* ✅ Clean, modular, SOLID-compliant architecture
* ✅ Easy to extend for new input/output formats

---

## 🧱 Architecture Overview

```
Controller
   ↓
Facade (Application Service)
   ↓
Factory → Strategy (Converter)
   ↓
LibreOffice (Headless Mode)
```

### Key Components

* **Controller**
  Exposes `/api/convert/word-to-pdf` endpoint for file upload and response handling.

* **Facade**
  Orchestrates conversion flow and hides internal complexity from the controller.

* **Factory**
  Selects the appropriate converter implementation based on input and output formats.

* **Strategy**
  Encapsulates conversion logic (currently Word → PDF using LibreOffice).

* **Template Method**
  Shares common LibreOffice invocation logic across converters.

* **Exception Handling**
  Centralized handling of conversion and validation errors.

---

## 📁 Project Structure

```
com.document.converter
 ├── controller
 │    └── DocumentController.java
 ├── facade
 │    └── DocumentConversionFacade.java
 ├── service
 │    └── factory
 │         └── ConverterFactory.java
 ├── strategy
 │    ├── DocumentConverter.java
 │    ├── AbstractLibreOfficeConverter.java
 │    └── WordToPdfLibreOfficeConverter.java
 └── exception
      └── ConversionException.java
```

---

## 🛠 Requirements

* **Java:** 21 or higher
* **Build Tool:** Gradle (wrapper included)
* **LibreOffice:** Installed and accessible via command line

### LibreOffice Installation

#### macOS (Recommended)

```sh
brew install --cask libreoffice
```

Verify:

```sh
/Applications/LibreOffice.app/Contents/MacOS/soffice --version
```

(Optional but recommended) Create a symlink:

```sh
sudo ln -s \
/Applications/LibreOffice.app/Contents/MacOS/soffice \
/usr/local/bin/libreoffice
```

Verify:

```sh
libreoffice --version
```

---

#### Ubuntu / Linux

```sh
sudo apt update
sudo apt install libreoffice
```

---

#### Windows

* Download from: [https://www.libreoffice.org/](https://www.libreoffice.org/)
* Add LibreOffice `program` directory to the system `PATH`

---

## ⚙️ Configuration

Edit `src/main/resources/application.yml`:

```yaml
spring:
  servlet:
    multipart:
      max-file-size: 10MB
      max-request-size: 10MB

converter:
  libreoffice-command: libreoffice
```

> On macOS, you may also configure:

```yaml
converter:
  libreoffice-command: /Applications/LibreOffice.app/Contents/MacOS/soffice
```

---

## ▶️ Getting Started

### Build and Run

```sh
./gradlew bootRun
```

The application will start on:

```
http://localhost:8080
```

---

## 🔌 API Usage

### Endpoint

```
POST /api/convert/word-to-pdf
```

### Request

* **Content-Type:** `multipart/form-data`
* **Field name:** `file`
* **Supported formats:** `.doc`, `.docx`

### Response

* **Content-Type:** `application/pdf`
* **Body:** Converted PDF file

---

### Example (curl)

```sh
curl -X POST \
  -F "file=@/path/to/document.docx" \
  http://localhost:8080/api/convert/word-to-pdf \
  --output output.pdf
```

---

### Example (Postman)

1. Method: **POST**
2. URL: `http://localhost:8080/api/convert/word-to-pdf`
3. Body → **form-data**
4. Key: `file` (Type: File)
5. Upload `.doc` or `.docx`
6. Send request and save response as `converted.pdf`

---

## 🧪 Testing

### Run Unit & Integration Tests

```sh
./gradlew test
```

### Testing Strategy

* **Unit Tests**: Converter logic, factory selection, facade delegation
* **Integration Tests**: Controller layer using MockMvc
* **Manual E2E Tests**: Postman or curl (LibreOffice invoked for real)

> LibreOffice is not mocked in end-to-end tests.

---

## 🔒 Production Considerations

* LibreOffice is **not thread-safe**
* Recommended approaches:

    * Semaphore / single-thread execution
    * Async processing with a queue (Kafka, SQS, etc.)
    * One conversion worker per pod in Kubernetes

---

## 🚀 Extending the Application

To support new formats:

1. Implement the `DocumentConverter` interface
2. Extend `AbstractLibreOfficeConverter` (if LibreOffice-based)
3. Annotate the implementation with `@Component`

The factory will automatically discover and use the new converter.

---

## 🚨 Common Issues

### `command not found: libreoffice`

* LibreOffice not installed or not in PATH
* Verify using `libreoffice --version`

### `No converter found`

* Unsupported input/output format

### `500 Internal Server Error`

* LibreOffice permission or configuration issue

---

## 🧠 Interview Talking Points

* SOLID-compliant, layered architecture
* Strategy + Factory for extensibility
* Facade to isolate controller from business logic
* External dependency isolation (LibreOffice)
* Production-grade design considerations

---