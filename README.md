# **java-ai-demo Backend Application**
End-to-end implementation of web application by using java, Spring Boot, Microservices
### References:
- [https://spring.io/guides/gs/spring-boot](https://medium.com/version-1/building-a-generative-ai-application-with-spring-ai-dce717e38526)

### Working with java ai POCs system in your IDE
**Prerequisites :**

The following items should be installed in your system:
- Java 17 or newer (full JDK, not a JRE)
- Ollama
- Git command line tool
-	Your preferred IDE
-	Eclipse with the m2e plugin. Note: when m2e is available, there is an m2 icon in Help -> About dialog. If m2e is not there, follow the install process here
-	Spring Tools Suite (STS)
-	IntelliJ IDEA
-	VS Code

 **Steps to run:**

-	On the command line run:
git clone https://github.com/Nehasawant22/ava-ai-demo.git
-	Inside Eclipse or STS:
Open the project via File -> Import -> Maven -> Existing Maven project, then select the root directory of the cloned repo.

-	Then either build on the command line ./mvnw generate-resources or use the Eclipse launcher (right-click on project and Run As -> Maven install) to generate the CSS. Run the application's main method by right-clicking on it and choosing Run As -> Java Application.
-	Inside IntelliJ IDEA:
In the main menu, choose File -> Open and select the banking-system pom.xml. Click on the Open button.
-	CSS files are generated from the Maven build. You can build them on the command line ./mvnw generate-resources or right-click on the banking-system project then Maven -> Generates sources and Update Folders.
-	A run configuration named BankingSystemApplication should have been created for you if you're using a recent Ultimate version. Otherwise, run the application by right-clicking on the BankingSystemApplication main class and choosing Run BankingSystemApplication.
-	Navigate to the Banking System Application
  Visit **http://localhost:8080** in your browser.


**sample postman requests**

curl --location 'http://localhost:8080/api/ai/explain' \
--header 'Content-Type: application/json' \
--data '{
    "code": "public int divide(int a, int b){ return a / b; }"
}
'

**Sample Response :**

I'll review the provided Java code and provide feedback on the following:

**1. Bugs:**
There are no syntax errors or runtime errors in this code. However, there is a potential bug if the user passes a zero as the divisor (`b`).

**Division by Zero:**
If the user passes a zero as the divisor, the program will throw an `ArithmeticException`. This is because division by zero is undefined in mathematics.

**2. Performance Issues:**
This code is quite simple and efficient. It performs a single operation: integer division. However, if the input values are very large, the result might exceed the maximum limit of an `int` in Java, which can lead to an overflow.

**3. Code Quality:**
The code is concise and easy to read. It follows the principle of "Single Responsibility Principle" (SRP), which states that each function or method should have only one reason to change.

However, the code could benefit from some additional checks to handle potential errors.

**4. Best Practices:**
Here are some best practices that can be applied to this code:

* Add a check for division by zero to avoid an `ArithmeticException`.
* Consider using a `try-catch` block to handle potential errors.
* Use a more descriptive variable name instead of `b` (e.g., `divisor`).

**5. Improved Code:**
Here's an improved version of the code:
```java
public int divide(int a, int b) {
    if (b == 0) {
        throw new ArithmeticException("Cannot divide by zero");
    }
    return a / b;
}
```
In this improved version, I've added a check for division by zero and thrown an `ArithmeticException` with a descriptive message. This makes the code more robust and user-friendly.

Alternatively, you could also consider using a `try-catch` block to handle the exception:
```java
public int divide(int a, int b) {
    try {
        return a / b;
    } catch (ArithmeticException e) {
        throw new RuntimeException("Cannot divide by zero", e);
    }
}
```
This approach allows you to handle the exception in a more controlled way and provide a better user experience.

**Additional Advice:**

* Consider using a `long` or `BigInteger` to handle very large numbers.
* Use a more descriptive variable name instead of `a` and `b` (e.g., `numerator` and `denominator`).
* Add Javadoc comments to explain the purpose of the method and its parameters.

