package chatbot;
import java.util.Random;
import java.util.Scanner;
import java.time.LocalTime;
import java.time.LocalDate;

public class AIChatBot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] unknownReplies = {
                "Interesting! Tell me more.",
                "I am still learning. Can you ask something else?",
                "Sorry, I don't understand that yet.",
                "Hmm... I need more training for that question.",
                "Can you rephrase your question?"
        };

        String[] greetings = {
                "Hello! Nice to meet you.",
                "Hi! How can I help you today?",
                "Hey! Welcome to the AI ChatBot.",
                "Hello there!"
        };

        System.out.println("========================================");
        System.out.println("        AI CHATBOT IN JAVA");
        System.out.println("========================================");
        System.out.println("Type 'bye' anytime to exit.");
        System.out.println();

        while (true) {

            System.out.print("You: ");
            String input = sc.nextLine().toLowerCase();

            // Greeting
            if (input.contains("hello") || input.contains("hi") || input.contains("hey")) {

                int index = random.nextInt(greetings.length);
                System.out.println("Bot: " + greetings[index]);
            }

            // Asking chatbot name
            else if (input.contains("your name")) {

                System.out.println("Bot: My name is Java AI ChatBot.");
            }

            // About creator
            else if (input.contains("who created you")) {

                System.out.println("Bot: I was created by a BTech CSE student using Java.");
            }

            // About Java
            else if (input.contains("java")) {

                System.out.println("Bot: Java is a powerful object-oriented programming language.");
            }

            // About AI
            else if (input.contains("ai") || input.contains("artificial intelligence")) {

                System.out.println("Bot: Artificial Intelligence helps machines learn and make decisions.");
            }

            // About internship
            else if (input.contains("internship")) {

                System.out.println("Bot: Internships help students gain practical experience and skills.");
            }

            // About student
            else if (input.contains("student")) {

                System.out.println("Bot: Students should focus on skills, projects, and consistency.");
            }

            // How are you
            else if (input.contains("how are you")) {

                System.out.println("Bot: I am functioning perfectly!");
            }

            // Time
            else if (input.contains("time")) {

                LocalTime time = LocalTime.now();
                System.out.println("Bot: Current time is: " + time.getHour() + ":" + time.getMinute());
            }

            // Date
            else if (input.contains("date")) {

                LocalDate date = LocalDate.now();
                System.out.println("Bot: Today's date is: " + date);
            }

            // Joke
            else if (input.contains("joke")) {

                System.out.println("Bot: Why do programmers hate nature? Because it has too many bugs!");
            }

            // Motivation
            else if (input.contains("motivate") || input.contains("motivation")) {

                System.out.println("Bot: Success comes from consistency and hard work.");
            }

            // Simple calculator addition
            else if (input.startsWith("add")) {

                try {

                    String[] numbers = input.split(" ");
                    int num1 = Integer.parseInt(numbers[1]);
                    int num2 = Integer.parseInt(numbers[2]);

                    System.out.println("Bot: Answer = " + (num1 + num2));

                } catch (Exception e) {

                    System.out.println("Bot: Please use format -> add 10 20");
                }
            }

            // Simple calculator subtraction
            else if (input.startsWith("subtract")) {

                try {

                    String[] numbers = input.split(" ");
                    int num1 = Integer.parseInt(numbers[1]);
                    int num2 = Integer.parseInt(numbers[2]);

                    System.out.println("Bot: Answer = " + (num1 - num2));

                } catch (Exception e) {

                    System.out.println("Bot: Please use format -> subtract 20 10");
                }
            }

            // Multiplication
            else if (input.startsWith("multiply")) {

                try {

                    String[] numbers = input.split(" ");
                    int num1 = Integer.parseInt(numbers[1]);
                    int num2 = Integer.parseInt(numbers[2]);

                    System.out.println("Bot: Answer = " + (num1 * num2));

                } catch (Exception e) {

                    System.out.println("Bot: Please use format -> multiply 5 6");
                }
            }

            // Division
            else if (input.startsWith("divide")) {

                try {

                    String[] numbers = input.split(" ");
                    int num1 = Integer.parseInt(numbers[1]);
                    int num2 = Integer.parseInt(numbers[2]);

                    System.out.println("Bot: Answer = " + (num1 / num2));

                } catch (Exception e) {

                    System.out.println("Bot: Please use format -> divide 10 2");
                }
            }

            // Weather
            else if (input.contains("weather")) {

                System.out.println("Bot: I cannot access live weather yet, but today seems like a good day for coding!");
            }

            // Goodbye
            else if (input.contains("bye") || input.contains("exit")) {

                System.out.println("Bot: Goodbye! Have a great day.");
                break;
            }

            // Default response
            else {

                int index = random.nextInt(unknownReplies.length);
                System.out.println("Bot: " + unknownReplies[index]);
            }
        }

        sc.close();
    }
}
