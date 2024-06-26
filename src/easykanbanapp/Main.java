/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package easykanbanapp;

import java.util.Scanner;
import javax.swing.JOptionPane;
/**
 *
 * @author khumo
 */

public class Main {
    public static void main(String[] args) {
        // Initializing choice and arrays
        int choice = 0;
        Array arrays = new Array();

        do {
            // Printing greeting and options
            JOptionPane.showMessageDialog(null, "Welcome to EasyKanban");

            choice = Integer.parseInt(JOptionPane.showInputDialog(null, "Press 1 to add a task(s).\nPress 2 to show report. \nPress 3 to delete a task. \nPress 4 to quit."));

            // Adding tasks
            if (choice == 1) {
                int amountOfTasks = Integer.parseInt(JOptionPane.showInputDialog(null, "How many tasks do you want to add?"));

                // Declaring array of tasks
                Task[] tasks = new Task[amountOfTasks];

                // Populating array
                for (int i = 0; i < amountOfTasks; i++) {
                    tasks[i] = new Task(i);
                }

                // Print all task details and accumulated hours
                JOptionPane.showMessageDialog(null, Task.printTaskDetails(amountOfTasks, tasks));

                // Assign these details to arrays
                arrays = new Array(amountOfTasks, tasks);

                JOptionPane.showMessageDialog(null, "Total duration of all entered tasks: " + Task.returnTotalHours(tasks) + " hours");

            }
            // Displaying tasks and other methods
            else if (choice == 2) {

                int choice2 = 0;
                do {
                    choice2 = Integer.parseInt(JOptionPane.showInputDialog(null, "Press 1 to display all tasks that are done."
                            + "\nPress 2 to display the task with the longest duration. \nPress 3 to search and display a task by name. "
                            + "\nPress 4 to search and display all tasks assigned to a certain developer, please refer to the developer by name and surname. "
                            + "\nPress 5 to display a report of all tasks entered."
                            + "\nPress 6 to go back to main menu."));
                    // To display all tasks done
                    if (choice2 == 1) {
                        JOptionPane.showMessageDialog(null, arrays.displayAllTasksDone());
                    }
                    // Display task with longest duration
                    else if (choice2 == 2) {
                        JOptionPane.showMessageDialog(null, arrays.displayLongestDuration());
                    }
                    // Search for a task by task name
                    else if (choice2 == 3) {
                        String nameSearched = JOptionPane.showInputDialog(null, "Enter task name:");

                        JOptionPane.showMessageDialog(null, arrays.searchTaskName(nameSearched));
                    }
                    // Search for all tasks by developer name
                    else if (choice2 == 4) {
                        String devSearched = JOptionPane.showInputDialog(null, "Enter developer name:");

                        JOptionPane.showMessageDialog(null, arrays.searchDeveloperName(devSearched));
                    }
                    // Show report
                    else if (choice2 == 5) {
                        JOptionPane.showMessageDialog(null, arrays.displayTasks());
                    }
                    else if (choice2 < 1 || choice2 > 6) {
                        JOptionPane.showMessageDialog(null, "Invalid choice.");
                    }

                } while (choice2 != 6);
            }
            // Deleting tasks
            else if (choice == 3) {
                String nameSearched = JOptionPane.showInputDialog(null, "Enter task name you would like to delete:");

                String x = JOptionPane.showInputDialog(null, "Are you sure you want to delete the following task(y/n):\n" + arrays.searchTaskName(nameSearched));

                if (x.equalsIgnoreCase("y")) {
                    arrays.deleteTask(nameSearched);
                    JOptionPane.showMessageDialog(null, "Task \"" + nameSearched + "\" was successfully deleted.");
                }
            }
            else if (choice < 1 || choice > 4) {
                JOptionPane.showMessageDialog(null, "Invalid choice. Please reenter your choice.");
            }

        } while (choice != 4);

        JOptionPane.showMessageDialog(null, "Goodbye!");
    }
}
