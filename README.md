# Student and Department Microservices

Two Spring Boot services registered on Eureka that communicate using OpenFeign.

| Project | Port | Purpose |
|---|---|---|
| Eureka server | 8761 | Service registry |
| Department service | 8081 | Department CRUD |
| Student service | 8082 | Student CRUD |

## Steps followed
1. Created a project for the Eureka server.
2. Created separate projects for the department and student services.
3. Implemented CRUD operations in both services, each with its MySQL database.
4. Created a `client` package in each service for OpenFeign:
   - Student service: `DepartmentClient` fetches department details.
   - Department service: `StudentClient` checks for students before a department is deleted.
5. Started the Eureka server, then both services.
6. Tested the APIs in Postman.

## How to run
1. Create the MySQL databases named in each `application.properties`.
2. Set the `DB_PASSWORD` environment variable.
3. Start the Eureka server, then the department service, then the student service.
4. Open http://localhost:8761 to check that both services are up.

## Endpoints
| Method | URL |
|---|---|
| POST, GET | `http://localhost:8081/api/departments` |
| GET, PUT, DELETE | `http://localhost:8081/api/departments/{id}` |
| POST, GET | `http://localhost:8082/api/students` |
| GET, PUT, DELETE | `http://localhost:8082/api/students/{id}` |
| GET | `http://localhost:8082/api/students/exists/department/{deptId}` |

## Screenshot: Eureka dashboard
![Both services up]
<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/5814f265-233c-4e6a-9da8-a99439470d7a" />


## Postman collection
See `postman/Eureka_Student_departments.postman_collection.json`.
