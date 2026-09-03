# Internet Data Usage Billing System

A Java console application that calculates monthly internet bills from a customer's plan and data usage. It supports multiple customers in one run.

## Plans

| Plan | Included data | Monthly fee | Excess usage rate |
|---|---:|---:|---:|
| Basic | 50 GB | $19.99 | $1.50/GB |
| Standard | 150 GB | $39.99 | $1.00/GB |
| Premium | 300 GB | $69.99 | $0.50/GB |

The bill is calculated as:

`monthly fee + max(0, data used - included data) * excess usage rate`

## Run

Requires Java 16 or newer because the program uses records.

```text
javac InternetBillingSystem.java
java InternetBillingSystem
```

The program validates customer count, text fields, plan names, and non-negative data usage. Plan names are case-insensitive.
