# Reclamation App — Java + MySQL (XAMPP)

## Folder Structure
```
reclamation-app/
├── src/
│   ├── DatabaseConnection.java
│   └── ReclamationApp.java
├── setup.sql
└── README.md
```

## Setup Steps

### 1. Start XAMPP
- Open XAMPP Control Panel
- Start **Apache** and **MySQL**

### 2. Create the Database
- Open browser → go to `http://localhost/phpmyadmin`
- Click **SQL** tab
- Copy and paste the content of `setup.sql`
- Click **Go**

### 3. Add MySQL JDBC Driver
- Download `mysql-connector-j-X.X.X.jar` from:
  https://dev.mysql.com/downloads/connector/j/
- Put the `.jar` file inside the `src/` folder

### 4. Compile
```bash
cd src
javac -cp .;mysql-connector-j-X.X.X.jar DatabaseConnection.java ReclamationApp.java
```

### 5. Run
```bash
java -cp .;mysql-connector-j-X.X.X.jar ReclamationApp
```

## Features
- ✅ Add a complaint (nom, email, objet, description)
- ✅ View all complaints
- ✅ Delete a complaint by ID
