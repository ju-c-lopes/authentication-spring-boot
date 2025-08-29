# Moira Platform Backend

This is a Spring Boot backend application for the Moira Platform, providing user authentication with JWT, social login (OAuth2), and password recovery features.

## Features

-   **Local Authentication**: User registration and login with email and password.
-   **JWT Support**: Secure, stateless authentication using JSON Web Tokens.
-   **Social Login**: OAuth2 integration with Google and LinkedIn.
-   **Password Recovery**: Secure flow for users to reset their forgotten passwords.
-   **API Documentation**: Integrated Swagger UI for easy API exploration and testing.
-   **Database**: In-memory H2 database for development.

## Prerequisites

-   Java 17 or later
-   Apache Maven 3.9 or later

## Setup and Configuration

1.  **Clone the repository:**

    ```bash
    git clone <your-repository-url>
    cd moira-platform
    ```

2.  **Configure Environment Variables:**
    This project uses OAuth2 for social logins, which requires client IDs and secrets from Google and LinkedIn. To keep these secrets secure, they are managed as environment variables.

    A script `set-env.ps1` is provided to simplify this process for PowerShell on Windows.

    -   Open the `set-env.ps1` file in the project root.
    -   Replace the placeholder values with your actual credentials from the Google Cloud Console and LinkedIn Developer Portal.

    ```powershell
    # set-env.ps1
    $env:GOOGLE_CLIENT_ID="your-google-client-id"
    $env:GOOGLE_CLIENT_SECRET="your-google-client-secret"
    $env:LINKEDIN_CLIENT_ID="your-linkedin-client-id"
    $env:LINKEDIN_CLIENT_SECRET="your-linkedin-client-secret"
    ```

3.  **Build the Project:**
    Open a terminal in the project root and run the following Maven command to build the project and download dependencies:
    ```bash
    mvn clean install
    ```

## Running the Application

1.  **Set Environment Variables (Windows):**
    In the same terminal session you intend to run the app, first execute the `set-env.ps1` script:

    ```powershell
    .\set-env.ps1
    ```
2.  **Set Environment Variables (Linux/MacOS):**
    In the same terminal session you intend to run the app, first execute the `set-env.sh` script:

    ```powershell
    .\set-env.ps1
    ```

    or

    ```bash
    chmod +x set-env.sh
    ./set-env.sh
    ```

3.  **Run the Application:**
    After setting the environment variables, start the Spring Boot application using Maven:
    ```bash
    mvn spring-boot:run
    ```
    The application will start on `http://localhost:8080` with the context path `/api`.

## API Endpoints

The application exposes the following endpoints.

### Authentication

-   `POST /api/auth/register`: Register a new user.
-   `POST /api/auth/login`: Authenticate a user and receive a JWT.
-   `POST /api/auth/forgot-password`: Initiate the password reset process for a user.
-   `POST /api/auth/reset-password`: Complete the password reset process with a valid token.

### Social Login

-   `GET /api/oauth2/authorization/google`: Initiates the Google login flow.
-   `GET /api/oauth2/authorization/linkedin`: Initiates the LinkedIn login flow.

### API Documentation

-   **Swagger UI**: `http://localhost:8080/api/swagger-ui.html`
    -   An interactive UI to explore and test API endpoints.
-   **OpenAPI Spec**: `http://localhost:8080/api/v3/api-docs`
    -   The raw OpenAPI 3.0 specification.

### Development Tools

-   **H2 Console**: `http://localhost:8080/api/h2-console`
    -   **JDBC URL**: `jdbc:h2:mem:moiradb`
    -   **User Name**: `sa`
    -   **Password**: (leave blank)
    -   A web-based console to interact with the in-memory H2 database.
