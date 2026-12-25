# Stock Management System (Task 03: Persist Records in Database)

**Internship:** Swynex Technologies — Java Developer Internship (Curriculum V2 / Task 03)  
**Environment:** JavaSE-21, Eclipse IDE, JDBC (Local Database)

## Overview

This project builds on **Task 01 (Model Stock Entities)** and **Task 02 (Implement Stock Movements)** by persisting warehouse stock movements and balances into a local relational database. It uses **JDBC `PreparedStatement`** queries to prevent SQL injection and **database transactions** (`setAutoCommit(false)`, `commit()`, and `rollback()`) to keep stock movement inserts and balance updates atomic and consistent.

## Project Structure

```text
StockManagementTask03/
├── src/
│   ├── Item.java                # Immutable stock item (final class, final sku)
│   ├── StockMovement.java       # Immutable stock movement with Direction enum (IN/OUT)
│   ├── StockBalance.java        # Tracks stock balances and prevents negative balances
│   ├── CsvStockLoader.java      # CSV parser with empty-file and duplicate-ID checks
│   ├── DatabaseConfig.java      # Local JDBC connection helper (no hardcoded secrets)
│   ├── StockRepository.java     # DAO using PreparedStatement and transactions
│   ├── Main.java                # Loads CSV data and persists movements to database
│   └── ValidationTest.java      # Automated checks for T01, T02, and T03
├── sql/
│   └── schema.sql               # Database table definitions (movements & balances)
├── data/
│   ├── practice-data.csv        # Supplied 24-record synthetic practice input
│   ├── data-dictionary.csv      # Field definitions and units
│   ├── mock-input.json          # Supplemental JSON copy of the 24 synthetic records
│   └── empty-input.csv          # Empty/header-only file used for T02 validation
├── docs/
│   └── README.txt               # Additional project notes
└── validation/
    ├── validation-results.csv   # Expected vs. observed test results and evidence
    └── *.png                    # Eclipse console & database viewer screenshots
```

## Input Data & Fields

All input files contain **synthetic practice data only** (no real customer records, passwords, or API keys):

* `movement_id` — Unique, immutable identifier for each stock movement (e.g., `MOVEMENT-0001`).
* `sku` — Immutable stock-keeping unit identifier for the item (e.g., `SKU-001`).
* `direction` — Movement direction (`IN` or `OUT`).
* `quantity` — Strictly positive integer quantity (`> 0`).
* `warehouse` — Non-empty warehouse identifier (e.g., `WH-A`, `WH-B`).

*(Note: `data/mock-input.json` mirrors the 24 synthetic CSV records in JSON format as a supplemental reference; `CsvStockLoader` reads CSV files.)*

## Database & Transaction Workflow

1. **Prepared Statements:** All `INSERT` and `UPDATE` queries use parameterized `PreparedStatement` objects to safely bind `movement_id`, `sku`, `direction`, `quantity`, and `warehouse`.
2. **Atomic Transactions:** Each movement runs with `connection.setAutoCommit(false)`.
   * On success, both the movement record and updated balance are committed (`connection.commit()`).
   * On error (such as duplicate `movement_id` or insufficient stock causing a negative balance), the transaction is rolled back (`connection.rollback()`).

## How to Run in Eclipse

1. Create your local database and execute `sql/schema.sql` to create the required tables.
2. Add the JDBC driver JAR for your local database to the project's **Build Path** (`Properties > Java Build Path > Libraries`).
3. Configure your local database URL and credentials via environment variables or a local non-committed config file (do **not** commit real passwords).
4. Import the project in Eclipse (**File > Import... > General > Existing Projects into Workspace**), confirming **JavaSE-21** is configured.
5. Right-click `src/Main.java` → **Run As > Java Application** to load `practice-data.csv` and persist valid records into the database.
6. Right-click `src/ValidationTest.java` → **Run As > Java Application** to run validation cases `T01`, `T02`, and `T03`.

## Validation Cases

Recorded in `validation/validation-results.csv`:

* **T01 (Normal input):** Valid inbound movement persists to the database and commits cleanly.
* **T02 (Missing or empty input):** Empty input file is rejected cleanly without writing partial records.
* **T03 (Constraint violation):** Outbound movement exceeding available balance (or duplicate movement ID) triggers a transaction rollback, leaving database balances unchanged and non-negative.

## Assumptions & Limitations

* **Assumptions:** Input CSV files follow the 5-column schema (`movement_id,sku,direction,quantity,warehouse`) with valid integer quantities and unique `movement_id` values. Initial stock balances start at `0` when no prior record exists.
* **Limitations:** Uses a local/sandbox relational database rather than a production cluster, runs via console output without a GUI, and uses simple comma splitting rather than full quoted-CSV parsing.
