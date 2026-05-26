# Task Tracker

A simple Java command-line task tracker built as part of my backend development journey.

This project is an early backend-focused practice project where I am learning how to work with core Java concepts such as file handling, serialization, user input, menu-driven programs, and persistent data storage. Some features are already working, while a few planned features are still in progress.

## About The Project

Task Tracker is a console-based application that lets a user manage tasks from the terminal. The program shows a menu, accepts user choices, and stores task data locally so that tasks are not lost immediately after the program exits.

The current version focuses on learning the backend logic behind a task management system before moving toward more advanced ideas like cleaner storage, APIs, databases, authentication, and frontend integration.

## Current Features

- Add a new task
- Delete a task by task number
- List saved tasks
- Store task data in a local file
- Preserve the next task number using Java serialization
- Menu-based CLI interaction

## Features Planned / Not Completed Yet

Some options are already shown in the menu but are not fully implemented yet:

- Update an existing task
- Mark a task as done
- List completed tasks
- List tasks that are not completed
- List tasks that are in progress
- Improve task storage format
- Add better input validation and error handling
- Replace file-based storage with a database in a future backend version

These unfinished parts are intentionally kept as part of the learning process and will be improved as the project grows.

## Tech Stack

- Java
- File handling
- Object serialization
- IntelliJ IDEA

## Project Structure

```text
TASK TRACKER/
├── src/
│   └── Main.java
├── data.json
├── data.txt
├── TASK TRACKER.iml
└── README.md
```

## How To Run

Clone or open the project in IntelliJ IDEA, then run `Main.java`.

You can also run it from the terminal:

```bash
javac src/Main.java
java -cp src Main
```

After starting the program, choose an option from the menu:

```text
1. ADD TASK
2. REMOVE TASK
3. UPDATE TASKS
4. MARKS AS DONE
5. LIST ALL COMPLETED TASKS
6. LIST TASKS NOT COMPLETED
7. LIST TASKS IN PROGRESS
8. EXIT
```

## Data Storage

The project currently uses local files for storage:

- `data.json` stores the task records.
- `data.txt` stores the task counter using serialization.

This is a learning step before moving toward a more production-like backend storage system such as a database.

## Backend Learning Goals

Through this project, I am practicing:

- Writing Java logic for real use cases
- Handling files for persistent storage
- Working with user input
- Structuring a menu-driven CLI application
- Managing task IDs
- Understanding how backend systems store and retrieve data
- Building projects step by step instead of only learning theory

## Future Improvements

- Use proper JSON parsing instead of manual string parsing
- Add task status values such as `TODO`, `IN_PROGRESS`, and `DONE`
- Add update and status-change functionality
- Improve exception handling
- Store data using a database
- Convert the project into a REST API
- Add tests for core task operations

## Status

This project is still under development. It represents one step in my backend journey, and I will continue improving it as I learn more.
