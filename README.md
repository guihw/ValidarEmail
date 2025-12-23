# Email Verification System

A Spring Boot application that implements user registration with email verification functionality using JWT tokens.

## Features

- User registration with encrypted passwords
- Email verification system using JWT tokens
- PostgreSQL database integration
- Email sending via SMTP (configured for Mailtrap)
- RESTful API endpoints
- Spring Security configuration

## Technologies Used

- **Java** with Spring Boot
- **Spring Security** for authentication and authorization
- **Spring Data JPA** for database operations
- **PostgreSQL** as the database
- **JWT (JSON Web Tokens)** for email verification tokens
- **BCrypt** for password encryption
- **JavaMailSender** for email delivery
- **Lombok** for reducing boilerplate code

## Project Structure

```
src/main/java/com/guilh/verificarlogin/
├── config/
│   └── SecurityConfig.java          # Security configuration
├── controller/
│   ├── RegisterController.java      # User registration endpoint
│   └── TokenVerificationController.java  # Email verification endpoint
├── dto/
│   └── UserDTO.java                 # Data transfer object
├── model/
│   ├── Status.java                  # Verification status enum
│   ├── TokenModel.java              # Token entity
│   └── UserModel.java               # User entity
├── repository/
│   ├── TokenModelRepository.java    # Token data access
│   └── UserModelRepository.java     # User data access
└── service/
    ├── EmailVerificationService.java # Email sending logic
    ├── TokenService.java            # Token creation and verification
    └── UserService.java             # User registration logic
```

## Setup

### Prerequisites

- Java 17 or higher
- PostgreSQL database
- Maven
- SMTP server credentials (Mailtrap recommended for development)

### Environment Variables

Create a `.env` file or set the following environment variables:

```properties
SECRETKEY=your_base64_encoded_secret_key_here
TOKEN=your_mailtrap_api_token
DBURL=jdbc:postgresql://localhost:5432/your_database_name
DBUSERNAME=your_database_username
DBPASSWORD=your_database_password
MAILTRAPHOST=smtp.mailtrap.io
MAILTRAPUSER=your_mailtrap_username
MAILTRAPPASSWORD=your_mailtrap_password
```

### Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd verificarlogin
```

2. Install dependencies:
```bash
mvn clean install
```

3. Configure your environment variables

4. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Register User

**POST** `/register`

Request body:
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "securepassword"
}
```

Response:
- `200 OK` - "Usuário criado com sucesso!"
- `400 Bad Request` - Registration failed

### Verify Email

**GET** `/api/auth/verify?token={token}`

Parameters:
- `token` - JWT token received via email

## How It Works

1. **User Registration**: When a user registers, their password is encrypted using BCrypt and stored in the database with `UNVERIFIED` status.

2. **Token Generation**: A JWT token is generated containing the user ID, with a 200-second expiration time.

3. **Email Dispatch**: A verification email is sent to the user's email address containing a verification link with the token.

4. **Email Verification**: When the user clicks the verification link, the token is validated. If valid and not expired, the user's status is updated to `VERIFIED`.

5. **Token Cleanup**: After successful verification, the token is deleted from the database.

## Security Features

- CSRF protection disabled (for API usage)
- Password encryption using BCrypt
- JWT token-based verification with expiration
- Public endpoints: `/register` and `/api/auth/verify`
- All other endpoints require authentication

## Database Schema

### Users Table
- `id` - Primary key
- `name` - User's full name
- `email` - User's email address
- `password` - Encrypted password
- `is_verified` - Verification status (VERIFIED/UNVERIFIED)

### Tokens Table
- `id` - Primary key
- `user_id` - Foreign key to users table
- `hashed_token` - JWT token string

## Development Notes

- The application uses `spring.jpa.hibernate.ddl-auto=create-drop`, which recreates the database schema on each startup. Change this to `update` or `validate` for production.
- Email verification tokens expire after 200 seconds (configurable in `TokenService.java`).
- The current email sender configuration uses JavaMailSender. There's commented code for Mailtrap API integration as an alternative.


## Contact

[Add your contact information here]
