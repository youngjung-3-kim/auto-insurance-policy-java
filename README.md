# Car Insurance Policy Management (Java)

A console-based Java application that models car insurance policies and policy owners using object-oriented principles, input validation, and formatted output.

## Files
- `KimCarInsurancePolicy.java`: Models insurance policy attributes (policy number, owner ID, issue/expiration dates, insured amount, VIN).
- `KimPolicyOwner.java`: Models policy owner contact, payment card, and ZIP code details.
- `KimTest.java`: CLI entry point that collects user input, validates date and numeric formats, and prints formatted object summaries.

## How to Run

Compile and run from the directory containing the `.java` files:

```bash
javac KimCarInsurancePolicy.java KimPolicyOwner.java KimTest.java
java KimTest
