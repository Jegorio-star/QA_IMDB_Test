# IMDb QA Automation Task

## Tech Stack
- Java 21
- Selenide
- TestNG
- Maven
- Allure

---

## How to run

1. Install Java 21
2. Open project in IntelliJ IDEA
3. Wait for Maven dependencies to load
4. Run test:
- Open `ImdbTest.java`
- Click green  Run button
- 
## Project Structure

TestProject1/
├── src/
│   └── test/
│       └── java/
│           └── ImdbTest.java
├── pom.xml
├── README.md
└── .gitignore

mvn test


---

## What test does

- Opens IMDb
- Searches for "QA"
- Selects first movie
- Opens movie page
- Prints 5 actors from top cast

---

## Notes

This is UI automation using Selenide.
