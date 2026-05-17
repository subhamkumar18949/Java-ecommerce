# Java E-Commerce Console Backend

A simple Java console-based e-commerce backend that supports:
- inventory loading/saving from file
- customer cart operations
- invoice generation
- sales history logging

## Features

- **Inventory Management**
  - Reads products from `data/inventory.txt`
  - Creates default inventory if file is missing
  - Persists updated stock after checkout
- **Cart & Checkout**
  - Add products with quantity validation
  - View cart and total amount
- **Invoice & Audit Logs**
  - Creates invoice text files in `data/`
  - Appends checkout records to `data/sales_history.log`

## Requirements

- Java JDK 8+ (recommended: JDK 17+)
- Bash shell (Git Bash / Linux / macOS terminal) for the commands below

## Project Structure

```text
ecommerce/
├── src/
│   └── com/
│       └── store/
│           ├── Main.java
│           ├── model/
│           │   ├── Cart.java
│           │   ├── Customer.java
│           │   └── Product.java
│           └── service/
│               ├── InventoryManager.java
│               └── InvoiceEngine.java
├── data/
│   ├── inventory.txt
│   ├── sales_history.log
│   └── invoice_*.txt
├── out/                      # compiled .class files
├── .vscode/settings.json
├── .classpath
├── .project
└── README.md
```

## Installation & Run (Bash Commands)

### 1. Clone repository

```bash
git clone https://github.com/subhamkumar18949/Java-ecommerce.git
cd Java-ecommerce
```

### 2. Compile

```bash
mkdir -p out
javac -d out src/com/store/Main.java src/com/store/model/*.java src/com/store/service/*.java
```

### 3. Run

```bash
java -cp out com.store.Main
```

## Usage Flow

1. Enter your name and email.
2. Choose menu options:
   - View products
   - Add to cart
   - Checkout
   - Exit
3. On successful checkout:
   - invoice file is generated in `data/`
   - `sales_history.log` is created/updated automatically

## Data Files

- `data/inventory.txt`  
  Product format:
  ```text
  P101, Laptop, 850.00, 10
  P102, Smartphone, 500.00, 15
  ```

- `data/sales_history.log`  
  Example:
  ```text
  [2026-05-18 03:49:09] ID: INV-1779056349149 | Customer: Subha | Total: $850.00
  ```

## Troubleshooting


- **"remote contains work that you do not have locally"**
  ```bash
  git pull --rebase origin main
  git push -u origin main
  ```

- **Java package/import errors in IDE**
  - Ensure `src/` is marked as source root.
  - Rebuild project after moving/renaming files.
