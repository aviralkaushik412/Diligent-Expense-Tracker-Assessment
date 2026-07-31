# AI Usage Notes

## AI Tools Used

- ChatGPT

---

## 1. AI-generated vs. manually written code

### AI-assisted

- Initial project structure and architecture planning
- Suggestions for REST endpoint design
- Basic implementation of model, repository, service, and controller classes
- Validation annotations
- Swagger documentation annotations
- Unit test structure
- README template

### Written and completed by me

- Created the Spring Boot project
- Implemented and organized the package structure
- Integrated and modified the generated code
- Fixed project configuration and dependency issues
- Tested every endpoint using Postman
- Added Swagger dependency and verified the documentation
- Ran and verified unit tests
- Refactored API responses using DTO classes
- Verified the application worked end-to-end

---

## 2. Validation and changes made

I reviewed all AI-generated code before adding it to the project.

The following changes were made after reviewing the generated code:

- Replaced plain text API responses with JSON response objects.
- Added validation annotations to ensure invalid requests are rejected.
- Improved API documentation using Swagger/OpenAPI annotations.
- Verified all endpoints manually using Postman.
- Executed unit tests and confirmed they passed successfully.
- Adjusted project dependencies and configuration to work correctly with Java 21 and Spring Boot 3.5.4.

---

## 3. AI suggestions not used

Some AI suggestions were intentionally not implemented:

- Using a database (H2/MySQL/JPA). The assignment explicitly allowed in-memory storage, so an in-memory repository was used.
- Introducing additional DTOs for every request and response. For a small assignment, this would have added unnecessary complexity.
- Adding authentication or security since it was outside the assignment scope.

---

## Reflection

AI helped speed up development by suggesting implementation ideas and improving documentation, but I verified the generated code, integrated it into the project, resolved configuration issues, tested the application, and ensured the final implementation met the assignment requirements.