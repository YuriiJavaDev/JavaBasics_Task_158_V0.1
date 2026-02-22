# Weekday Iterator (JavaBasics_Task_158_V0.1)

## 📖 Description
This project demonstrates how to retrieve and iterate through all constants defined in a Java `enum`. By using the built-in `values()` method, we can programmatically access the entire set of days in a week, which is a fundamental requirement for building task schedulers and calendar applications.

## 📋 Requirements Compliance
- **Task**: Define a `DayOfWeek` enum and print all its values.
- **Enums**: `MONDAY` through `SUNDAY`.
- **Mechanism**: Use `DayOfWeek.values()` and a `for` loop.
- **Goal**: Automate the display of all possible enum constants.

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
The `values()` method is a static method automatically added by the Java compiler to every enum. It returns an array containing all the constants of the enum in the order they are declared. Using a `for` loop to iterate over this array is the cleanest and most efficient way to process enum members.

## 📋 Expected result
```text
SUNDAY
MONDAY
TUESDAY
WEDNESDAY
THURSDAY
FRIDAY
SATURDAY
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    ├── DayOfWeek.java
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

public enum DayOfWeek {
    SUNDAY,
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY
}
```
```java
package com.yurii.pavlenko;

public class Solution {
    public static void main(String[] args) {

        DayOfWeek[] days = DayOfWeek.values();

        for (int i = 0; i < days.length; i++) {
            System.out.println(days[i]);
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
