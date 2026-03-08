# Password Storage and Retrieval from JSON

## Overview
The test framework now stores both the **generated email** and **password** in a JSON file (`target/generated_emails.json`) during user registration, and retrieves them automatically when needed.

---

## JSON File Structure

**Location:** `target/generated_emails.json`

**Content Example:**
```json
{
  "lastGeneratedEmail": "testuser_20260308_023850_4a77cba1@testuser.com",
  "lastGeneratedPassword": "Password@123",
  "dateTime": "2026-03-08 02:38:50",
  "timestamp": 1772930330323
}
```

---

## How It Works

### 1. During Registration (Storing Credentials)

**Feature File:** `registration.feature`
```gherkin
Scenario Outline: Successful user registration with auto-generated email
  When User enters first name as <firstName>
  And User enters last name as <lastName>
  And User enters auto-generated email
  And User enters password as <Password>
  And User enters confirm password as <ConfirmPassword>
  And User clicks the register button
  
  Examples:
    | firstName | lastName | Password      | ConfirmPassword |
    | John      | Doe      | Password@123  | Password@123    |
```

**What Happens:**
1. Email is auto-generated: `testuser_20260308_023850_4a77cba1@testuser.com`
2. Password is entered: `Password@123`
3. When "User clicks the register button", both are saved to JSON:
   ```java
   EmailStorage.saveGeneratedEmailAndPassword(generatedEmail, registrationPassword);
   ```

---

### 2. During Admin Login (Retrieving Credentials)

**Feature File:** `admin.feature`
```gherkin
Scenario Outline: Admin login and manage users
  Given Admin logs in after registration with <newUserPassword>
  
  Examples:
    | newUserPassword |
    | Password@123    |
```

**What Happens:**
1. Email is retrieved from JSON:
   ```java
   String email = EmailStorage.getLastGeneratedEmail();
   ```
2. Password is retrieved from JSON:
   ```java
   String savedPassword = EmailStorage.getLastGeneratedPassword();
   ```
3. If saved password exists, it's used; otherwise, the parameter is used as fallback
4. Console output shows:
   ```
   ✓ Retrieved generated email from file: testuser_20260308_023850_4a77cba1@testuser.com
   ✓ Retrieved generated password from file: Password@123
   Using email from JSON: testuser_20260308_023850_4a77cba1@testuser.com
   Using password from JSON: Password@123
   ```

---

## Code Implementation

### EmailStorage.java (Utility Class)

**Save Credentials:**
```java
public static void saveGeneratedEmailAndPassword(String email, String password) {
    Map<String, Object> data = new HashMap<>();
    data.put("lastGeneratedEmail", email);
    if (password != null) {
        data.put("lastGeneratedPassword", password);
    }
    data.put("timestamp", System.currentTimeMillis());
    data.put("dateTime", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
    
    // Write to JSON file
    gson.toJson(data, fileWriter);
}
```

**Retrieve Email:**
```java
public static String getLastGeneratedEmail() {
    Map<String, Object> data = gson.fromJson(fileReader, Map.class);
    return (String) data.get("lastGeneratedEmail");
}
```

**Retrieve Password:**
```java
public static String getLastGeneratedPassword() {
    Map<String, Object> data = gson.fromJson(fileReader, Map.class);
    return (String) data.get("lastGeneratedPassword");
}
```

---

### RegistrationStepDefinitions.java

**Store password when entered:**
```java
@When("^User enters password as (.+)$")
public void user_enters_password_as_password(String password) {
    this.registrationPassword = password;  // Store for later
    registrationPage.enterPassword(password);
}
```

**Save to JSON when registering:**
```java
@When("User clicks the register button")
public void user_clicks_the_register_button() {
    if (generatedEmail != null && registrationPassword != null) {
        EmailStorage.saveGeneratedEmailAndPassword(generatedEmail, registrationPassword);
    }
    registrationPage.clickRegisterButton();
}
```

---

### LoginSteps.java

**Retrieve and use credentials:**
```java
@Given("Admin logs in after registration with {}")
public void adminLogsInAfterRegistrationWithPassword(String password) {
    // Retrieve from JSON
    String email = EmailStorage.getLastGeneratedEmail();
    String savedPassword = EmailStorage.getLastGeneratedPassword();
    
    // Use saved password if available, otherwise use parameter
    String passwordToUse = (savedPassword != null) ? savedPassword : password;
    
    System.out.println("Using email from JSON: " + email);
    System.out.println("Using password from JSON: " + passwordToUse);
    
    adminPage.newUserdetails(email, passwordToUse);
}
```

---

## Benefits

✅ **Automated:** Credentials automatically saved and retrieved
✅ **Reliable:** No manual copying/pasting of credentials between scenarios
✅ **Flexible:** Fallback to parameter if JSON file doesn't exist
✅ **Traceable:** JSON file can be inspected for debugging
✅ **Reusable:** Multiple scenarios can use the same credentials

---

## Usage in Test Scenarios

### Scenario 1: Registration followed by Admin Login
1. User registers with auto-generated email and password
2. Credentials saved to JSON
3. Admin logs in using credentials from JSON
4. Admin approves the user

### Scenario 2: Multiple Logins
1. Registration saves credentials to JSON
2. Admin login retrieves from JSON
3. User login can also retrieve from JSON
4. All scenarios use the same consistent credentials

---

## Console Output Example

```
✓ Generated email stored in: target/generated_emails.json
  Email: testuser_20260308_023850_4a77cba1@testuser.com
  Password: Password@123

✓ Retrieved generated email from file: testuser_20260308_023850_4a77cba1@testuser.com
✓ Retrieved generated password from file: Password@123
Using email from JSON: testuser_20260308_023850_4a77cba1@testuser.com
Using password from JSON: Password@123
```

---

## File Locations

- **Storage Class:** `src/test/java/utils/EmailStorage.java`
- **JSON File:** `target/generated_emails.json`
- **Registration Steps:** `src/test/java/stepDefinitions/RegistrationStepDefinitions.java`
- **Login Steps:** `src/test/java/stepDefinitions/LoginSteps.java`

---

## Notes

- JSON file is created automatically in the `target` directory
- File persists between test runs (until manually deleted or overwritten)
- Password in JSON is plain text (for test purposes only)
- For production, consider encryption if storing in version control

---

**Status:** ✅ Password retrieval from JSON file is now fully implemented and functional

