@echo off
title Smart Traffic Fine Management System
cd /d "%~dp0src"
echo Compiling...
javac Main.java Person.java Admin.java Officer.java VehicleOwner.java Vehicle.java Violation.java FineCalculator.java DataStore.java FileHandler.java ReportGenerator.java AdminMenu.java OfficerMenu.java OwnerMenu.java
echo Running...
java Main
pause
```

Save it and close.

---

### ✅ Step 3 — Run it
Just **double click `run.bat`** every time you want to run the program!

It will automatically:
- ✅ Open CMD
- ✅ Navigate to your folder
- ✅ Compile all files
- ✅ Run the program

---

### 📁 Your final folder structure:
```
Trafficfine/
├── src/
│   ├── Main.java
│   ├── Person.java
│   └── ... all .java files
├── data/          ← auto created when you run
└── run.bat        ← double click this to run!