# 📝 Blog Post REST API - Spring Boot

Aplikasi backend REST API menggunakan **Spring Boot**, **MySQL**, **Hibernate ORM**, **Flyway** dan **JWT**.

---

## 🚀 Cara Menjalankan Aplikasi

### 1. Jalankan Docker Compose
Masuk ke folder utama aplikasi dan jalankan perintah berikut di terminal untuk menjalankan MySQL:
```bash
sudo docker compose up -d
```

### 2. Jalankan Aplikasi
Untuk menjalankan server lokal, jalankan perintah berikut di terminal:
```bash
./mvnw spring-boot:run
```
REST API sekarang dapat diakses di alamat `http://localhost:8080`.

---

## 📊 Daftar Endpoint API

| Method     | Endpoint      | Proteksi JWT | Deskripsi                                                                    |
|:-----------|:--------------|:------------:|:-----------------------------------------------------------------------------|
| **POST**   | `/register`   |     ❌ No     | Mendaftarkan user baru                                                       |
| **POST**   | `/login`      |     ❌ No     | Login menggunakan email dan password. Return JWT token                       |
| **GET**    | `/posts`      |     ❌ No     | Mengambil semua post (public)                                                |
| **GET**    | `/posts/{id}` |     ❌ No     | Mengambil 1 post berdasarkan ID                                              |                          
| **POST**   | `/posts`      |     Yes      | Membuat post baru. Hanya untuk user yang sudah login (token JWT harus valid) |
| **PUT**    | `/posts/{id}` |     Yes      | Mengubah isi post. Hanya dapat dilakukan oleh pemilik post                   |
| **DELETE** | `/posts/{id}` |     Yes      | Menghapus post. Hanya dapat dilakukan oleh pemilik post                      |

---

## 🔐 Format JSON

**POST** `/register`

###    Request
```json
{
    "name" : "User",
    "email": "user@mail.com",
    "password": "A.cde123"
}
```

### 🟢 Response Sukses (201 Created)
```json
{
  "success": true,
  "message": "User registered successfully",
  "data": {
    "id": 1,
    "name": "User",
    "email": "user@mail.com"
  }
}
```

### 🔴 Response Gagal (409 Conflict)
```json
{
  "success": false,
  "message": "Duplicate entry 'user@mail.com'",
  "data": null
}
```

**POST** `/register`

###    Request
```json
{
  "name" : "User",
  "email": "usermail.com",
  "password": "A.cde123"
}
```

### 🔴 Response Gagal (400 Bad Request)
```json
{
  "success": false,
  "message": "Validation failed",
  "data": [
    "email: must be a well-formed email address"
  ]
}
```

**POST** `/login`

###    Request
```json
{
  "email": "user@mail.com",
  "password": "A.cde123"
}
```

### 🟢 Response Sukses (200 OK)
```json
{
  "success": true,
  "message": "Logged in successfully",
  "data": {
    "token": "eyJhbGciOiJSUzI1NiJ9."
  }
}
```

**POST** `/login`

###    Request
```json
{
  "email": "user@mail.com",
  "password": "wrongpassword"
}
```

### 🔴 Response Gagal (401 Unauthorized)
```json
{
  "success": false,
  "message": "Invalid login credentials",
  "data": null
}
```

**GET** `/posts`

### 🟢 Response Sukses (200 OK)
```json
{
  "success": true,
  "message": "All posts",
  "data": [
    {
      "id": 1,
      "content": "Post 1",
      "createdAt": "2026-06-29T22:01:09",
      "updatedAt": "2026-06-29T22:01:09",
      "authorId": 1
    },
    {
      "id": 2,
      "content": "Post 2",
      "createdAt": "2026-06-29T22:04:35",
      "updatedAt": "2026-06-29T22:04:35",
      "authorId": 1
    }
  ]
}
```

**GET** `/posts/1`

### 🟢 Response Sukses (200 OK)
```json
{
  "success": true,
  "message": "Post 1",
  "data": {
    "id": 1,
    "content": "Post 1",
    "createdAt": "2026-06-29T22:01:09",
    "updatedAt": "2026-06-29T22:01:09",
    "authorId": 1
  }
}
```

**GET** `/posts/9`

### 🔴 Response Gagal (404 Not Found)
```json
{
  "success": false,
  "message": "Post 9 is not found",
  "data": null
}
```

**POST** `/posts`
Header `Authorization: Bearer eyJhbGciOiJSUzI1NiJ9.`

###    Request
```json
{
  "content": "Post 1"
}
```

### 🟢 Response Sukses (201 Created)
```json
{
  "success": true,
  "message": "Post created",
  "data": {
    "id": 1,
    "content": "Post 1",
    "createdAt": "2026-06-29T22:01:08.947237",
    "updatedAt": "2026-06-29T22:01:08.947294",
    "authorId": 1
  }
}
```

**PUT** `/posts/1`
Header `Authorization: Bearer eyJhbGciOiJSUzI1NiJ9.`

###    Request
```json
{
  "content": "Post 1 updated"
}
```

### 🟢 Response Sukses (200 OK)
```json
{
  "success": true,
  "message": "Post updated",
  "data": {
    "id": 1,
    "content": "Post 1 updated",
    "createdAt": "2026-06-29T22:01:09",
    "updatedAt": "2026-06-29T22:25:10.742511",
    "authorId": 1
  }
}
```

**PUT** `/posts/9`
Header `Authorization: Bearer eyJhbGciOiJSUzI1NiJ9.`

###    Request
```json
{
  "content": "Post 9 updated"
}
```

### 🔴 Response Gagal (404 Not Found)
```json
{
  "success": false,
  "message": "Post 9 is not found",
  "data": null
}
```

**DELETE** `/posts/1`
Header `Authorization: Bearer eyJhbGciOiJSUzI1NiJ9.`

### 🟢 Response Sukses (200 OK)
```json
{
    "success": true,
    "message": "Post deleted",
    "data": null
}
```

**DELETE** `/posts/9`
Header `Authorization: Bearer eyJhbGciOiJSUzI1NiJ9.`

### 🔴 Response Gagal (404 Not Found)
```json
{
  "success": false,
  "message": "Post 9 is not found",
  "data": null
}
```

---

## 🛠️ Stack Teknologi & Library

*   **Framework**: Spring Boot
*   **Database**: MySQL
*   **Database ORM**: Hibernate
*   **Database Migration**: Flyway
*   **Token Security**: Nimbus Jose JWT
*   **Password Hashing**: `BCryptPasswordEncoder`
