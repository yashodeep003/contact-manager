# Contact Manager

🚀 **[View Live Demo](https://your-deployed-link.com)**

A full-stack, **contact management web application** built with **Spring Boot** (Java 17) on the backend and **Thymeleaf + Tailwind CSS** on the frontend. Each registered user gets a private, authenticated space to store, organize, and manage their own contacts — complete with cloud image uploads and Google sign-in.

## Features

### Authentication & Accounts
- Email/password signup and login secured with Spring Security (BCrypt password hashing)
- **Google OAuth2** login as an alternative sign-in method, with a custom success handler for account provisioning
- Protected routes — all `/user/**` endpoints require authentication; everything else is public
- User profiles with name, email, phone, bio, and profile picture

### Contact Management (CRUD)
- Add, view, update, and delete contacts
- Each contact stores: name, email, phone number, address, description, profile picture, website link, and LinkedIn link
- Mark contacts as **favorites**
- Attach multiple **social links** to a single contact
- Search through your contact list
- Dashboard and sidebar-driven UI for browsing "My Contacts"

### Image Uploads
- Contact and profile pictures are uploaded to **Cloudinary** rather than stored locally
- Custom file validators enforce image type/size rules before upload (max 5MB)

### Data Layer
- **MySQL** for production data via Spring Data JPA / Hibernate
- Clean entity relationships: `Users` → `Contact` → `SocialLink` (one-to-many with cascading deletes)

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.1.5 |
| Security | Spring Security, BCrypt, OAuth2 (Google) |
| Persistence | Spring Data JPA + Hibernate, MySQL (prod), H2 (test) |
| Templating | Thymeleaf |
| Styling | Tailwind CSS 3.4 |
| Image storage | Cloudinary |
| Build tools | Maven (with Maven Wrapper), npm |
| Utilities | Lombok |

## Project Structure

```
src/main/java/com/cm/ContactManager/
├── config/          # Security, CORS, and app configuration
├── controllers/      # Page and API controllers
├── entities/          # JPA entities (Users, Contact, SocialLink, Provides)
├── exceptions/       # Custom exception handling
├── forms/             # Form-binding DTOs
├── helpers/           # Session helpers, flash messaging
├── repo/               # Spring Data JPA repositories
├── services/          # Service interfaces
├── servicesImpl/     # Service implementations
└── validators/        # Custom file/input validators

src/main/resources/
├── application.properties
├── static/             # CSS, JS, images
└── templates/          # Thymeleaf HTML views
```

## Getting Started

### Prerequisites
- Java 17+
- Maven (or use the included wrapper, `mvnw`)
- Node.js & npm (for building Tailwind CSS)
- A running MySQL instance
- A Cloudinary account (for image uploads)
- A Google OAuth2 client ID/secret (for Google sign-in)

### 1. Clone the repository
```bash
git clone https://github.com/yashodeep003/contact-manager.git
cd contact-manager
```

### 2. Configure environment variables
The app reads configuration from environment variables (see `src/main/resources/application.properties`). Set the following before running:

```bash
export MYSQL_HOST=localhost
export MYSQL_PORT=3306
export MYSQL_DB=contactmanager
export DB_USERNAME=root
export DB_PASSWORD=your_db_password

export GOOGLE_CLIENT_ID=your_google_client_id
export GOOGLE_CLIENT_SECRET=your_google_client_secret

export CLOUDINARY_CLOUD_NAME=your_cloudinary_cloud_name
export CLOUDINARY_API_KEY=your_cloudinary_api_key
export CLOUDINARY_API_SECRET=your_cloudinary_api_secret

export PORT=8081
```

> ⚠️ **Security note:** `application.properties` currently ships with a hardcoded fallback database password. Before deploying or open-sourcing this project further, remove the default and require `DB_PASSWORD` to be set explicitly.

### 3. Build the Tailwind CSS
```bash
npm install
npm run build-css
```
Use `npm run watch-css` during development to rebuild styles automatically on change.

### 4. Run the application
```bash
./mvnw spring-boot:run
```
The app will be available at `http://localhost:8081` (or whichever `PORT` you configured).

### 5. Run tests
```bash
./mvnw test
```
Tests run against an in-memory H2 database, so no external MySQL connection is needed.

## Roadmap Ideas
- [ ] REST API documentation (Swagger/OpenAPI)
- [ ] Email/phone verification flows (fields already exist on `Users`)
- [ ] Contact export (vCard/CSV)
- [ ] Pagination and sorting for large contact lists
