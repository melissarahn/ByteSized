# ByteSized
# 1. Project Overview
**Project Name:** ByteSized
**Team Name:** MelBee Tech
**Team Member:** Melissa Rahn
**Course:** CSI 2300
**University:** Oakland University
**Semester:** Fall 2026
**Project Status:** Completed

### Project Overview
ByteSized is a Java-based desktop wellness application designed to simplify healthy living through manageable daily habits, personalized wellness tracking, and positive reinforcement. 

### Motivation & Vision
My primary motivation for developing ByteSized comes from my academic background. My first degree is in dietetics, and I am currently working on my second degree in computer science. 

During my time working in the field of nutrition, I saw how traditional nutrition tracking tools often do more harm than good, leading to obsessive calorie counting, mental overwhelm, and abandoned health goals. The key to long-term wellness is building sustainable daily habits rather than obsessing over nutritional numbers.

ByteSized combines my background in dietetics with my passion for computer science to create an approachable wellness companion that shifts the focus toward manageable, "byte-sized" routines.

### Description
ByteSized provides a centralized desktop wellness dashboard that incorporates personalized user profiles, daily affirmations, hydration tracking, exercise tracking, allergen checking, and nutritional tracking. 

The application was developed independently using Java, JavaFX, and object-oriented programming principles. 

# 2. Application Features
ByteSized provides the following wellness tracking features:

- **Personalized User Profiles:** Standard User, Athlete, and Medical Diet profiles.
- **Daily Affirmations:** Positive reinforcement to encourage sustainable wellness habits.
- **Hydration Tracking:** Records daily water intake and displays progress toward a hydration goal.
- **Exercise Tracking:** Records physical activity duration and displays progress toward a daily exercise goal.
- **Allergen Checker:** Compares entered food items against the user's listed allergens for Medical Diet profiles.
- **Nutrition Tracking:** Records meals and calculates daily totals for calories, protein, carbohydrates, and fat.
- **Daily Reset:** Clears daily wellness tracking information while maintaining the active user profile during the application session.
- **Input Validation:** Rejects invalid entries and provides feedback through the dashboard.

# 3. Technologies Used
ByteSized was developed using the following tools and technologies:

| Technology | Purpose |
| --- | --- |
| Java | Core programming language and application logic |
| JavaFX 21.0.9 | Graphical user interface development |
| Apache NetBeans | Integrated development environment (IDE) |
| Apache Maven | Dependency management and project build automation |
| GitHub | Version control and project documentation |
| Mermaid | UML class diagram and JavaFX scene graph creation | 

# 4. Object-Oriented Programming Concepts
ByteSized demonstrates the practical application of programming concepts covered in CSI 2300.

### Object-Oriented Programming

- **Encapsulation:** Private class attributes and public methods manage access to application data.
- **Abstraction:** The `UserProfile` and `Habit` abstract classes define shared structures and behaviors.
- **Inheritance:** Specialized user profile and wellness habit classes extend their respective parent classes.
- **Polymorphism:** Subclasses provide specialized implementations of `getRestrictions()` and `calculateProgress()`.

### Additional Programming Concepts

- **Conditional Statements:** Input validation, profile selection, and allergen checking.
- **Loops:** Processing collections and evaluating allergen information.
- **Arrays:** Storing affirmation statements and allergen lists.
- **Strings:** Managing user information, food names, and personalized messages.
- **Recursion:** Calculating nutritional totals through the `RecipeNode` class.
- **Collections:** Organizing wellness habits and nutritional entries.
- **Event Handling:** Responding to JavaFX button actions and user interactions. 

# 5. UML Class Diagram
The UML diagram illustrates the final object-oriented architecture of ByteSized, including its classes, attributes, methods, and relationships.

The diagram demonstrates inheritance, abstraction, aggregation, and recursive relationships within the application.

<img width="8097" height="8192" alt="ByteSized - Final UML Class Diagram-2026-12-07-023242" src="https://github.com/user-attachments/assets/6b14ce1f-73fc-4024-9602-441f37352e34" />

# 6. JavaFX Scene Graph
The JavaFX scene graph illustrates the hierarchical structure of the ByteSized graphical user interface.

The application uses a primary Stage, a Scene, and a root VBox layout to organize the dashboard into functional sections.

These sections include:
- User Profile Setup
- Welcome Header
- Daily Affirmations
- Hydration Tracking
- Exercise Tracking
- Allergen Checker
- Nutrition Tracking
- Global Actions

The scene graph demonstrates how JavaFX layout containers and interface controls work together to create an organized and interactive wellness dashboard.

<img width="8192" height="1317" alt="ByteSized - Final JavaFX Scene Graph-2026-12-07-024141" src="https://github.com/user-attachments/assets/ba213dd1-0fb0-419f-9629-c85a62615aa6" />

# 7. System Requirements
The following software is required or recommended to run ByteSized:

| Requirement | Specification |
| --- | --- |
| Operating System | Windows, macOS, or Linux |
| Java Development Kit (JDK) | Java 17 or newer (Java 21 recommended) |
| JavaFX | Version 21.0.9 |
| Build Tool | Apache Maven |
| IDE | Apache NetBeans (recommended) |
| Internet Connection | Required for initial Maven dependency downloads |

JavaFX dependencies are managed automatically through the Maven configuration file (`pom.xml`).

A separate JavaFX SDK installation is not required when running the application through Maven.

# 8. Installation and Running the Application

### Downloading ByteSized

1. Navigate to the ByteSized GitHub repository.
2. Select the green **Code** button.
3. Select **Download ZIP**.
4. Extract the downloaded ZIP file to your computer.

### Option 1: Running with Apache NetBeans (Recommended)
1. Open Apache NetBeans.
2. Select **File > Open Project**.
3. Navigate to the extracted ByteSized Maven project folder containing `pom.xml`.
4. Open the project.
5. Right-click the project and select **Clean and Build**.
6. Right-click the project and select **Run**.
7. The ByteSized wellness dashboard will launch.

### Option 2: Running with Maven
1. Open a terminal or command prompt.
2. Navigate to the ByteSized project directory containing `pom.xml`.
3. Execute the following command:

```bash
mvn clean javafx:run
```

Maven will download any required dependencies, compile the project, and launch the application.

### Using ByteSized
Once the application launches, users can configure their profile, view daily affirmations, track hydration and exercise, check listed allergens, and log nutritional information.

Detailed instructions for each feature are provided in the ByteSized User Manual.

# 9. Project Documentation
ByteSized includes two comprehensive manuals and a final project presentation.

### Project Manuals

| Document | Description |
| --- | --- |
| [User Manual](docs/ByteSized-User-Manual.pdf) | Provides installation instructions, application navigation, and step-by-step guidance for using each wellness tracking feature. |
| [Implementation Manual](docs/ByteSized-Implementation-Manual.pdf) | Provides technical documentation covering system architecture, class descriptions, object-oriented programming concepts, JavaFX implementation, input validation, and application testing. |

### Final Project Presentation

The final presentation provides an overview of the project's motivation, application features, UML class diagram, object-oriented programming concepts, JavaFX implementation, and lessons learned.

| Format | File |
| --- | --- |
| PowerPoint | [ByteSized Final Presentation (.pptx)](presentation/ByteSized-Final.pptx) |
| PDF | [ByteSized Final Presentation (.pdf)](presentation/ByteSized-Final.pdf) |

# 10. Known Limitations
ByteSized was developed as a functional desktop wellness application within the scope of the CSI 2300 semester project.

### Current Limitations
- **Temporary Data Storage:** User profiles and wellness tracking data are stored in memory and are not retained after the application closes.
- **Manual Data Entry:** Users must manually enter exercise, food, and nutritional information.
- **Fixed Wellness Goals:** Hydration and exercise goals are predefined.
- **Allergen Checking:** The application uses text-based comparisons and cannot guarantee food safety.
- **Historical Tracking:** The application does not maintain long-term wellness records.
- **Desktop Application:** ByteSized does not currently support mobile devices.

### Future Development
Potential improvements for future versions of ByteSized include:
- Persistent data storage
- Customizable wellness goals
- Historical wellness tracking and progress reports
- Integration with nutritional databases
- Expanded ingredient and allergen information
- Automated unit testing
- Mobile application development

# 11. Author

**Melissa Rahn**
MelBee Tech
Oakland University
CSI 2300 | Fall 2026

ByteSized was independently designed, developed, tested, and documented by Melissa Rahn as a semester project for CSI 2300.

[GitHub Profile](https://github.com/melissarahn)

---

*Building healthy habits, one byte at a time.*

**ByteSized | MelBee Tech | 2026**


