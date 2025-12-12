# Offline Business Management App

A production-ready, offline-first Android application developed in Java with Room Database and MVVM architecture.

## Features
- **Dashboard**: KPI Cards (Sales, Stock, Parties) and Recent Transactions.
- **Transactions**: Record Sales and Purchases with itemized entry.
- **Inventory**: Real-time stock tracking with low-stock alerts.
- **Party Ledger**: Full transaction history per party with running balance.
- **Backup**: JSON Export/Import.
- **Reports**: Basic PDF Export.

## Setup Instructions

1. **Open in Android Studio**: Select the `OfflineBizApp` folder.
2. **Build**: Wait for Gradle sync to complete.
3. **Run**: Deploy to emulator or device (Min SDK 24).

### Key Credentials
- **First Run**: Set up your Username and 4-digit PIN.
- **Login**: Use the PIN to unlock the app.

## Architecture
- **Layered Architecture**: View -> ViewModel -> Repository -> DAO -> Room Database.
- **Concurrency**: All DB writes performed on background threads via `ExecutorService`.
- **UI**: Material Components, XML Layouts.

## Ledger Calculation
The Ledger shows a running balance calculated sorting transactions by date:
- **Sale**: Adds to debit (Receivable), reduces stock.
- **Purchase**: Adds to credit (Payable), increases stock.
- **Payment**: Adjusts balance accordingly.
