# Book Dataset Parser (Java + OpenCSV)

A simple Java project to parse a CSV of books using OpenCSV. 
Demonstrates LowLevelDesign OOPS concepts with three classes: `Driver`, `Reader`, and `Book`.

## Project Structure
```
OOPS/
├── bookDataset/
│   ├── Book.java
│   ├── Driver.java
│   └── Reader.java
├── lib/                # external jars (OpenCSV + dependencies)
└── README.md
```
## How to Compile and Run

1. Compile all files:
   ```bash
   javac -cp "lib/*" bookDataset/*.java
2. Run the program : 
    ```bash 
    java -cp "lib/*:." bookDataset.Driver
    
## LLD Design Overview
  - The structure is divided into three classes: Driver, Reader, and Book.
  - Driver contains the main method and core query logic.
  - Reader handles parsing the CSV file using OpenCSV.
  - Book is the model class, with the in-memory dataset stored as a list of Book objects.

## Why Download OPENCSV : 
  - Handles quoted fields automatically (e.g., "5,000 Awesome Facts...")
  - No need to manually split(",")
  - For installing dependecies: 

  

  ### OpenCSV and Dependecies 

  ```
  curl -L -o opencsv-5.9.jar \
    https://repo1.maven.org/maven2/com/opencsv/opencsv/5.9/opencsv-5.9.jar

  curl -L -o commons-lang3-3.14.0.jar \
    https://repo1.maven.org/maven2/org/apache/commons/commons-lang3/3.14.0/commons-lang3-3.14.0.jar

  curl -L -o commons-text-1.10.0.jar \
    https://repo1.maven.org/maven2/org/apache/commons/commons-text/1.10.0/commons-text-1.10.0.jar

  ```

