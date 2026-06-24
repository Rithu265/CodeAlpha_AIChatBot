import java.util.Scanner;
import java.time.LocalDateTime;
public class AIChatBot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("========================================");
        System.out.println("      CODEALPHA AI CHATBOT");
        System.out.println("========================================");
        System.out.println("Type 'help' to see available commands.");
        System.out.println("Type 'bye' to exit.");
        String userInput;
        while (true) {
            System.out.print("\nYou: ");
            userInput = sc.nextLine().toLowerCase();
            if (userInput.equals("hi") || userInput.equals("hello")) {
                System.out.println("Bot: Hello! Welcome to CodeAlpha AI ChatBot.");
            } else if (userInput.contains("name")) {
                System.out.println("Bot: My name is CodeAlpha AI ChatBot.");
            } else if (userInput.contains("java")) {
                System.out.println("Bot: Java is an Object-Oriented Programming language.");
            } else if (userInput.contains("python")) {
                System.out.println("Bot: Python is a popular language used in AI and Data Science.");
            } else if (userInput.contains("oop")) {
                System.out.println("Bot: OOP stands for Object-Oriented Programming.");
            } else if (userInput.contains("project")) {
                System.out.println("Bot: Projects help improve practical coding skills.");
            } else if (userInput.contains("internship")) {
                System.out.println("Bot: Internships provide real-world industry experience.");
            } else if (userInput.contains("time")) {
                System.out.println("Bot: Current Time: " + LocalDateTime.now());
            } else if (userInput.equals("help")) {
                System.out.println("\nAvailable Commands:");
                System.out.println("- hello");
                System.out.println("- java");
                System.out.println("- python");
                System.out.println("- oop");
                System.out.println("- project");
                System.out.println("- internship");
                System.out.println("- time");
                System.out.println("- name");
                System.out.println("- bye");
            } else if (userInput.equals("bye")) {
                System.out.println("Bot: Thank you for chatting. Goodbye!");
                break;
            } else {
                System.out.println("Bot: Sorry, I don't understand that question.");
            }
        }
        sc.close();
    }
}

