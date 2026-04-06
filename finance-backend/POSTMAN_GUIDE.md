# How to Use With Postman (No Security)

Since Spring Security has been completely removed from this API, all endpoints are fully open and do not require any Authorization tokens. You can hit them directly.

## 1. Register a User (Optional)
- **URL**: `http://localhost:8080/api/auth/register`
- **Method**: `POST`
- **Body** (raw -> JSON):
```json
{
  "username": "testUser",
  "password": "password123",
  "role": "ADMIN"
}
```

## 2. Login (Optional)
- **URL**: `http://localhost:8080/api/auth/login`
- **Method**: `POST`
- **Body** (raw -> JSON):
```json
{
  "username": "testUser",
  "password": "password123"
}
```
*Note: This will merely return a dummy token along with user info, since proper JWT security is disabled.*

## 3. Test Records API

All Record APIs are now fully open to any user/request.

### Create a Record
- **URL**: `http://localhost:8080/api/records`
- **Method**: `POST`
- **Body** (raw -> JSON):
```json
{
    "amount": 2500.50,
    "type": "INCOME",
    "category": "Salary",
    "date": "2026-04-01",
    "notes": "April Salary"
}
```

### View All Records
- **URL**: `http://localhost:8080/api/records`
- **Method**: `GET`

### Update a Record
- **URL**: `http://localhost:8080/api/records/1` (e.g. ID `1`)
- **Method**: `PUT`
- **Body** (raw -> JSON):
```json
{
    "amount": 3000.00,
    "type": "INCOME",
    "category": "Salary Bonus",
    "date": "2026-04-02",
    "notes": "Includes bonus"
}
```

### Delete a Record
- **URL**: `http://localhost:8080/api/records/1` (e.g. ID `1`)
- **Method**: `DELETE`

### View Dashboard Summary
- **URL**: `http://localhost:8080/api/dashboard/summary`
- **Method**: `GET`
