# Secure Account Manager

A Java-based account management and authentication project designed to explore object-oriented programming and fundamental application security concepts.

## Features

- User account registration
- USER and ADMIN roles
- Secure password hashing using PBKDF2-HMAC-SHA256
- Unique randomly generated salt for each password
- Password verification without storing plaintext passwords
- Failed login attempt tracking
- Automatic account lockout after three failed login attempts
- Login blocking for locked accounts
- ADMIN-only account unlocking
- Security event logging
- Automated unit tests with JUnit

## Security Features

Passwords are not stored in plaintext.

Each user receives a unique randomly generated salt, and passwords are derived using PBKDF2-HMAC-SHA256.

The project also uses a secure comparison method when verifying password hashes.

Authentication-related events are recorded, including:

- USER_CREATED
- LOGIN_SUCCESS
- LOGIN_FAILED
- ACCOUNT_LOCKED
- LOGIN_BLOCKED
- ACCOUNT_UNLOCKED_BY_ADMIN

## Technologies

- Java 17
- Maven
- JUnit 5
- PBKDF2-HMAC-SHA256
- SecureRandom
- Java Collections
- Object-Oriented Programming

## Project Structure

```text
secure-account-manager/
├── pom.xml
├── src/
│   ├── main/
│   │   └── java/
│   │       └── dev/
│   │           └── leadevpro/
│   │               ├── App.java
│   │               ├── AccountManager.java
│   │               ├── User.java
│   │               ├── Role.java
│   │               ├── PasswordHasher.java
│   │               └── SecurityEvent.java
│   └── test/
│       └── java/
│           └── dev/
│               └── leadevpro/
│                   ├── AppTest.java
│                   └── PasswordHasherTest.java
├── README.md
└── .gitignore
```

## How It Works

A user is registered with a username, password and role.

Before the account is stored, a unique salt is generated and the password is processed using PBKDF2-HMAC-SHA256.

During authentication, the submitted password is verified against the stored password hash and salt.

If a user enters an incorrect password, the failed login counter increases.

After three failed login attempts, the account is automatically locked.

A locked account cannot authenticate even with the correct password until an administrator unlocks it.

Only users with the ADMIN role can unlock a locked account.

## Example

The application demonstrates the following authentication flow:

User registered: true  
Admin registered: true  
Correct login: true  
Failed attempts: 3  
Account locked: true  
Login after lock: false  
Account unlocked by admin: true  
Login after unlock: true

The application also records security events generated during this process.

## Compile the Project

From the project directory, run:

mvn compile

A successful compilation should end with:

BUILD SUCCESS

## Run Tests

Run all automated tests with:

mvn test

The current test suite contains 14 tests covering account management, authentication, account lockout, administrator permissions and password hashing.

A successful test run should report:

Tests run: 14  
Failures: 0  
Errors: 0  
Skipped: 0

BUILD SUCCESS

## Tested Behaviour

The automated test suite verifies that:

- A new user can be registered
- Duplicate usernames are rejected
- A correct password allows authentication
- An incorrect password is rejected
- An account is locked after three failed login attempts
- Authentication is blocked after account lockout
- Security events are generated
- An administrator can unlock a locked account
- A normal user cannot unlock another account
- A user can authenticate again after an administrator unlocks the account
- The same password and salt generate the same derived hash
- Different salts generate different hashes
- Password verification accepts the correct password
- Password verification rejects an incorrect password

## Purpose

This project was created to develop practical Java programming skills while exploring object-oriented programming, authentication, access control, secure password storage, account lockout mechanisms and automated testing.

It complements my Python Security Log Analyzer project by focusing on the generation and management of authentication-related security events rather than log analysis.

## Disclaimer

This project is intended for educational and portfolio purposes. It demonstrates fundamental authentication and application security concepts and is not intended to be used as a production authentication system.