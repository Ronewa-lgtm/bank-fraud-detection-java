# Banking Fraud Detection Simulator

A Java-based banking fraud detection simulator that analyses financial transactions using rule-based fraud detection and risk scoring.

## Overview

This project simulates a simple banking system where transactions are analysed for potentially fraudulent behaviour.

The system assigns a risk score to transactions based on predefined rules and flags transactions that reach a specified risk threshold.

## Features

- Account creation
- User login
- Deposits
- Withdrawals
- Money transfers
- Transaction history
- Rule-based fraud detection
- Transaction risk scoring
- Suspicious transaction detection
- Risk level classification
- Java object-oriented programming

## Fraud Detection

The system analyses transactions using multiple rules, including:

- Large transaction amounts
- Unusual transaction locations
- Transactions occurring at unusual times
- Multiple transactions within a short period

Each rule contributes to the transaction's overall risk score.

Example:

```text
Transaction Amount: R18,000
Transaction Location: Johannesburg
Usual Location: Cape Town
Transaction Time: 02:00

Risk Score: 75/100
Risk Level: HIGH
Status: FLAGGED
