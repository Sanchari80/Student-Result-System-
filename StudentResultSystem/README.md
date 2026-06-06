# Student Result System
**Course:** SE-409 – Advanced Enterprise Java  
**Student:** Sanchari Karmakar  
**ID:** 0272230005101003

---

## Project Structure

```
StudentResultSystem/
├── src/
│   └── studentresult/
│       └── StudentResultSystem.java   ← main source file
├── lib/
│   └── mysql-connector-j-*.jar        ← place JDBC driver here
├── database_setup.sql                 ← run this in MySQL first
└── README.md
```

---

## Step 1 – Download MySQL JDBC Driver

Download **MySQL Connector/J** from:  
https://dev.mysql.com/downloads/connector/j/

Place the `.jar` file inside the `lib/` folder.

---

## Step 2 – Setup the Database

Open a terminal and run:

```bash
mysql -u root -p < database_setup.sql
```

Or paste the SQL manually in MySQL Workbench / phpMyAdmin.

---

## Step 3 – Edit DB Password (if needed)

Open `src/studentresult/StudentResultSystem.java` and update line ~15:

```java
private static final String DB_PASS = "your_password_here";
```

---

## Step 4 – Compile

```bash
cd StudentResultSystem

javac -cp "lib/*" -d out src/studentresult/StudentResultSystem.java
```

> **Windows:**  use `;` instead of `:` in the classpath separator  
> ```cmd
> javac -cp "lib\*" -d out src\studentresult\StudentResultSystem.java
> ```

---

## Step 5 – Run

```bash
java -cp "out:lib/*" studentresult.StudentResultSystem
```

> **Windows:**
> ```cmd
> java -cp "out;lib\*" studentresult.StudentResultSystem
> ```

---

## Step 6 – Run in VS Code (Terminal only)

1. Open the `StudentResultSystem` folder in VS Code  
2. Open the integrated terminal (`Ctrl + \``)  
3. Run the compile + run commands from Step 4 & 5 above

---

## Step 7 – Push to Git

```bash
# inside StudentResultSystem/
git init
git add .
git commit -m "SE-409: Student Result System - Sanchari Karmakar"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
git push -u origin main
```

Replace `YOUR_USERNAME` and `YOUR_REPO` with your actual GitHub details.

---

## Expected Output

```
=========================================
   SE-409  Advanced Enterprise Java
   Student Result System
   Student : Sanchari Karmakar
   ID      : 0272230005101003
=========================================

[DB] Connected to MySQL successfully.

[DB] Table 'students' ready.

[INSERT] Sanchari Karmakar     | Sub1:85  Sub2:90  Sub3:78  | Total:253 | Grade:A
[INSERT] Rahim Uddin           | Sub1:72  Sub2:68  Sub3:75  | Total:215 | Grade:B+
[INSERT] Priya Das             | Sub1:91  Sub2:88  Sub3:95  | Total:274 | Grade:A+
[INSERT] Karim Hossain         | Sub1:55  Sub2:60  Sub3:58  | Total:173 | Grade:C
[INSERT] Nusrat Jahan          | Sub1:40  Sub2:45  Sub3:38  | Total:123 | Grade:F

=== All Student Records ===

╔══════╦════════════════════╦══════════╦══════════╦══════════╬═══════╦═══════╗
║  ID  ║        Name        ║ Subject1 ║ Subject2 ║ Subject3 ║ Total ║ Grade ║
╠══════╬════════════════════╬══════════╬══════════╬══════════╬═══════╬═══════╣
║ 1    ║ Sanchari Karmakar  ║   85     ║   90     ║   78     ║  253  ║  A    ║
...
╚══════╩════════════════════╩══════════╩══════════╩══════════╩═══════╩═══════╝

[DONE] Program finished successfully.
```

---

## Grading Logic

| Average (out of 100) | Grade |
|----------------------|-------|
| ≥ 90                 | A+    |
| ≥ 80                 | A     |
| ≥ 70                 | B+    |
| ≥ 60                 | B     |
| ≥ 50                 | C     |
| ≥ 40                 | D     |
| < 40                 | F     |
