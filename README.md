<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Simple Console To-Do List Manager (Java)</title>
    <style>
        /* Basic styling for better readability in a browser, similar to GitHub's markdown */
        body { font-family: -apple-system, BlinkMacMacSystemFont, "Segoe UI", Helvetica, Arial, sans-serif, "Apple Color Emoji", "Segoe UI Emoji", "Segoe UI Symbol"; line-height: 1.6; color: #24292e; max-width: 900px; margin: 20px auto; padding: 0 20px; }
        h1, h2, h3, h4, h5, h6 { border-bottom: 1px solid #eaecef; padding-bottom: 0.3em; margin-top: 24px; margin-bottom: 16px; font-weight: 600; line-height: 1.25; }
        h1 { font-size: 2em; }
        h2 { font-size: 1.5em; }
        h3 { font-size: 1.25em; }
        code { background-color: rgba(27,31,35,.05); border-radius: 3px; font-family: SFMono-Regular,Consolas,Liberation Mono,Menlo,Courier,monospace; padding: 0.2em 0.4em; }
        pre { background-color: rgba(27,31,35,.05); border-radius: 3px; padding: 16px; overflow: auto; line-height: 1.45; }
        pre code { background: none; padding: 0; }
        a { color: #0366d6; text-decoration: none; }
        a:hover { text-decoration: underline; }
        ul { padding-left: 2em; }
        ul li { margin-bottom: 0.5em; }
    </style>
</head>
<body>

    <h1>🚀 Simple Console To-Do List Manager (Java)</h1>

    <p>A straightforward console-based To-Do List application built in Java. This application allows users to manage their daily tasks directly from the command line, with features to add, view, mark as complete, and delete tasks. All tasks are automatically saved to a file for persistence across sessions.</p>

    <p>This project was developed as a learning exercise to demonstrate core Java concepts such as:</p>
    <ul>
        <li>Object-Oriented Programming (OOP)</li>
        <li><code>ArrayList</code> for data storage</li>
        <li>File I/O (Object Serialization) for persistence</li>
        <li>User input handling with <code>Scanner</code></li>
        <li>Basic command-line interface (CLI) development</li>
    </ul>

    <h2>✨ Features</h2>
    <ul>
        <li><strong>Add Tasks:</strong> Quickly add new tasks with a description.</li>
        <li><strong>View Tasks:</strong> See all your current tasks, clearly indicating their completion status.</li>
        <li><strong>Mark as Complete:</strong> Mark specific tasks as done.</li>
        <li><strong>Delete Tasks:</strong> Remove unwanted tasks from your list.</li>
        <li><strong>Persistent Storage:</strong> All tasks are automatically saved to a file (<code>tasks.ser</code>) and loaded when the application starts, ensuring your list is always up-to-date.</li>
    </ul>

    <h2>🛠️ Technologies Used</h2>
    <ul>
        <li>Java Development Kit (JDK) 8+</li>
        <li>Standard Java Libraries</li>
    </ul>

    <h2>📦 How to Compile and Run</h2>
    <p>To get this To-Do List Manager up and running on your system, follow these simple steps:</p>

    <h3>1. Prerequisites:</h3>
    <ul>
        <li>Ensure you have a Java Development Kit (JDK) installed (version 8 or newer is recommended). You can download it from <a href="https://www.oracle.com/java/technologies/downloads/">Oracle</a> or use an OpenJDK distribution like <a href="https://adoptium.net/">Adoptium</a>.</li>
        <li>Make sure the <code>javac</code> and <code>java</code> commands are accessible from your system's command prompt/terminal (i.e., your JDK's <code>bin</code> directory is in your system's <code>PATH</code> environment variable).</li>
    </ul>

    <h3>2. Clone the Repository (or Download Files):</h3>
    <p>If this were a GitHub repository, you'd clone it:</p>
    <pre><code>git clone https://github.com/your-username/TodoListApp.git
cd TodoListApp</code></pre>
    <p>Otherwise, ensure all three <code>.java</code> files (<code>Task.java</code>, <code>TodoListManager.java</code>, <code>TodoApp.java</code>) are in the same directory.</p>

    <h3>3. Compile the Java Source Files:</h3>
    <p>Open your command prompt or terminal, navigate to the directory where you saved the <code>.java</code> files, and compile them:</p>
    <pre><code>javac *.java</code></pre>
    <p>This command will create <code>.class</code> files for <code>Task</code>, <code>TodoListManager</code>, and <code>TodoApp</code>.</p>

    <h3>4. Run the Application:</h3>
    <p>After successful compilation, run the main application:</p>
    <pre><code>java TodoApp</code></pre>

    <h2>🎮 How to Use</h2>
    <p>Once the application starts, you'll see a menu in your console:</p>
    <pre><code>--- To-Do List Application ---
1. Add Task
2. View Tasks
3. Mark Task Complete
4. Delete Task
5. Exit
------------------------------
Enter your choice:
</code></pre>
    <ul>
        <li><strong>To add a task:</strong> Enter <code>1</code>, then type your task description.</li>
        <li><strong>To view tasks:</strong> Enter <code>2</code>.</li>
        <li><strong>To mark a task complete:</strong> Enter <code>3</code>, then the number corresponding to the task you wish to mark.</li>
        <li><strong>To delete a task:</strong> Enter <code>4</code>, then the number corresponding to the task you wish to delete.</li>
        <li><strong>To exit:</strong> Enter <code>5</code>.</li>
    </ul>
    <p>Your tasks will be saved automatically, so you can exit and restart the application, and your list will remain intact!</p>

    <h2>📂 Project Structure</h2>
    <pre><code>TodoListApp/
├── Task.java               # Defines the Task object (description, status)
├── TodoListManager.java    # Manages the list of tasks (add, view, complete, delete, save/load)
├── TodoApp.java            # Main application logic, handles user interaction and menu
├── tasks.ser               # (Generated) Binary file for persistent task storage
└── README.md               # This file
</code></pre>

    <h2>🤝 Contributing</h2>
    <p>This project is a simple learning example. However, feel free to fork the repository, suggest improvements, or fix bugs!</p>

    <h2>📝 License</h2>
    <p>This project is open source and available under the <a href="LICENSE">MIT License</a>.</p>

</body>
</html>
