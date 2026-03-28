# CS305 Security Analysis Project

This project was completed as a requirement for the SNHU CS305 course.

## Client Brief

Artemis Financial is a financial consulting company that develops individualized plans for its customers, including savings, retirement, investments, and insurance. To bolster their internal security and protect sensitive client data, they needed to update their software to meet modern security best practices.

The primary issue I addressed was implementing a secure communication protocol (HTTPS/SSL encryption) and adding a data verification step (checksum) to deliver a production-quality, secure application. I also conducted a comprehensive vulnerability assessment and generated a mitigation report.

## Project Successes and Value of Security

I successfully identified software security vulnerabilities by conducting a thorough audit using the OWASP Dependency-Check tool. I also effectively refactored the code to ensure no backend data or stack traces were leaked, minimizing the exposure of internal workings.

Coding securely is critical because it protects sensitive user data from exploitation. For a consulting firm like Artemis Financial, robust software security adds immense value to the company's overall well-being by maintaining regulatory compliance, protecting their brand reputation, and preserving customer trust.

## Biggest Challenge

The most challenging part of the vulnerability assessment was sorting through 150+ flagged vulnerabilities and summarizing the correct issues without repetition or reader fatigue. I overcame this by strategically using suppression rules to filter out low-confidence and duplicate reports, ensuring the final assessment was highly relevant and actionable.

## Security Layers and Future Assessments

To increase layers of security, I used the Java Keytool to securely generate a public-private key pair, enabling the HTTPS/SSL security protocol. I also implemented a secure SHA-256 algorithm for cryptographic signature validation (checksum) and ensured all exceptions were captured to return simple, secure error messages instead of system details.

In the future, I will continue to use OWASP Top 10 guidelines to assess vulnerabilities. To decide on mitigation techniques, I plan to implement best practices like strict input validation, multiple layers of authentication, and authorization models like Role-Based Access Control (RBAC) or Attribute-Based Access Control (ABAC).
Functionality and Security Verification

To ensure the code and software application were functional and secure, I performed manual functional testing by compiling and running the application, successfully verifying the HTTPS endpoint in a browser. After refactoring the code to add the cipher and certificate, I ran a secondary static test using the OWASP Dependency-Check tool to confirm that my changes did not introduce any new security vulnerabilities.

## Tools and Resources

The resources and tools I found most helpful, and will continue to use in future tasks, include the NIST National Vulnerability Database for researching CVEs, the OWASP Top 10 for secure coding guidelines, and the OWASP Dependency-Check tool for identifying and resolving known vulnerabilities in project dependencies.

## Portfolio Highlights

If showing this project to a future employer, I would highlight my ability to navigate software engineering with a security-first mindset. Specifically, I would showcase my work in securing edge cases (like preventing stack trace exposure for unhandled exceptions), successfully generating and deploying self-signed certificates, and my ability to interpret, filter, and act upon complex vulnerability reports.
