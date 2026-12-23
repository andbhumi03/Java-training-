# Employee Management System with JWT

## Setup
1. Create a Mysql database named `employee_jwt_db`:
   ```sql
   CREATE DATABASE employee_jwt_db;
   ```
2. Update `src/main/resources/application.properties` with your Mysql password and JWT secret.
3. Open the folder in IntelliJ IDEA and reload Maven to download dependencies.
4. Run `EmployeeManagementApplication.java`.

## Testing Roles
Public registration creates users with role `EMPLOYEE`. To test `ADMIN` or `HR` endpoints, update one user in Mysql:
```sql
UPDATE employees SET role = 'ADMIN' WHERE email = 'your-email@example.com';
```
