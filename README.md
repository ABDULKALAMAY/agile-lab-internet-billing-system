# Monthly internet billing

Java console calculator for monthly data plans, excess usage charges and total customer revenue.

The [billing program](src/main/java/com/example/InternetBillingSystem.java) asks for the customer count, name, ID, plan and data usage. It charges only for usage above the allowance.

| Plan | Included data | Monthly fee | Per extra GB |
|---|---:|---:|---:|
| Basic | 50 GB | $19.99 | $1.50 |
| Standard | 150 GB | $39.99 | $1.00 |
| Premium | 300 GB | $69.99 | $0.50 |

Try `1`, `Demo`, `001`, `Basic` and `60` on separate lines. The first 50 GB are included. The extra 10 GB add $15.

## Run from the repository root

Use JDK 17 and Maven 3.9. This repository tracks some build output under `target/`. Run the example in a disposable clone if you want to keep your working tree clean.

```sh
mvn clean test
java -cp target/classes InternetBillingSystem
```

## Example output

```text
Base fee : $19.99
Extra GB : 10.00 GB
Extra fee: $15.00
TOTAL    : $34.99
```

The [test suite](src/test/java) contains one automated test. Maven writes the results to `target/surefire-reports/`.
