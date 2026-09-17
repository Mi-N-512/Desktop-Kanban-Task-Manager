/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poe_code_fix;

import java.util.Arrays;
import javax.swing.JOptionPane;

/**
 *
 * @author Contributor
 */

public class Task {
    //global var 
    int numTasks = 0;

    //instance
    private static POEFinal obj = new POEFinal();

    public static void menu() {

        int choice;
        do {
            String input = JOptionPane.showInputDialog(
                    null,
                    "Welcome to EasyKanban!\nPlease choose an option:"
                    + "\nOption 1). Add Tasks"
                    + "\nOption 2). Show report"
                    + "\nOption 3). Quit",
                    "Contributor's App",
                    JOptionPane.PLAIN_MESSAGE
            );
            choice = Integer.parseInt(input);

            switch (choice) {
                case 1:
                    JOptionPane.showMessageDialog(null, "Add Tasks");

                    // Get the number of tasks from the user
                    int numTasks = Integer.parseInt(JOptionPane.showInputDialog(null, "How many tasks do you wish to enter?"));
                    int totalDuration = 0; // Accumulator for total duration

                    for (int counter = 0; counter < numTasks; counter++) {
                        // Get task details from the user
                        String taskName = JOptionPane.showInputDialog(null, "What is the Name of the task?");

                        // Loop until the task description is within the character limit
                        String taskDescription;
                        do {
                            taskDescription = JOptionPane.showInputDialog(null, "Enter the description of the task?");
                            if (taskDescription.length() > 50) {
                                JOptionPane.showMessageDialog(null, "Please enter a task description of less than 50 characters.");
                                Boolean stat = checkTaskDescription(taskDescription);
                                System.out.println("The status of the tasks description is " + stat);
                            } else {
                                JOptionPane.showMessageDialog(null, "Task successfully captured");
                                Boolean stat = checkTaskDescription(taskDescription);
                                System.out.println("The status of the tasks description is " + stat);
                            }
                        } while (taskDescription.length() > 50);

                        String developerName = JOptionPane.showInputDialog(null, "Enter the first and last name of the developer.");

                        // Get task duration from the user
                        int duration;
                        String durationInput;
                        do {
                            durationInput = JOptionPane.showInputDialog(null, "How long did the task take to complete?(Hours)");
                            duration = Integer.parseInt(durationInput);
                        } while (duration <= 0);

                        totalDuration = returnTotalHours(totalDuration, duration); // Accumulate the task duration

                        // Generate the task ID
                        String taskId = createTaskID(taskName, developerName, counter);

                        // Get task status from the user
                        int statusOption = Integer.parseInt(JOptionPane.showInputDialog(null,
                                "Option 1.) To do\n"
                                + "Option 2.) Done\n"
                                + "Option 3.) Doing"));

                        String taskStatus;

                        // Determine the task status based on user input
                        switch (statusOption) {
                            case 1:
                                taskStatus = "To do";
                                break;
                            case 2:
                                taskStatus = "Done";
                                break;
                            case 3:
                                taskStatus = "Doing";
                                break;
                            default:
                                taskStatus = "Unknown";
                                break;
                        }

                        //method to populate array
                        taskOrder(developerName, taskName, numTasks, duration, statusOption);

                        // Display the task details
                        String taskDetails = printTaskDetails(taskName, taskDescription, developerName, durationInput, taskId, taskStatus);

                        JOptionPane.showMessageDialog(null, taskDetails, "Task Details", JOptionPane.INFORMATION_MESSAGE);

                    }

                    // Display the total duration
                    JOptionPane.showMessageDialog(null, "Total Duration: " + totalDuration, "Total Duration", JOptionPane.INFORMATION_MESSAGE);

                    break;

                case 2:
                    obj.kanbanOptionsMenu();
                    break;

                case 3:
                    JOptionPane.showMessageDialog(null, "Goodbye!");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Invalid choice. Please enter a valid number.");
                    break;
            }
        } while (choice != 3);
    }

// Method to check if the task description is within the character limit
    public static boolean checkTaskDescription(String taskDescription) {
        if (taskDescription.length() > 50) {
            return false;
        } else {
            return true;
        }
    }

// Method to create the task ID
    public static String createTaskID(String taskName, String developerName, int counter) {
        String firstLetters = taskName.substring(0, Math.min(2, taskName.length())).toUpperCase();
        String[] names = developerName.split(" ");
        String firstName = names[0];
        String lastThreeLetters;
        if (firstName.length() <= 3) {
            lastThreeLetters = firstName.toUpperCase();
        } else {
            lastThreeLetters = firstName.substring(firstName.length() - 3).toUpperCase();
        }
        String taskId = firstLetters + ":" + (counter) + ":" + lastThreeLetters;
        return taskId.toUpperCase();
    }

// Method to format and return the task details
    public static String printTaskDetails(String taskN, String taskDes, String devName, String duraInput, String taskId, String taskStat) {
        String taskDetails = "Task Name: " + taskN
                + "\nTask Description: " + taskDes
                + "\nDeveloper: " + devName
                + "\nTask Duration: " + duraInput
                + "\nTask ID: " + taskId
                + "\nTask Status: " + taskStat;
        return taskDetails;
    }

// Method to accumulate the total hours
    public static int returnTotalHours(int currentTotal, int hours) {
        return currentTotal + hours;
    }

    public static void taskOrder(String developer, String taskName, int taskID, int duration, int status1) {
    String status;
    switch (status1) {
        case 1:
            status = "To do";
            break;
        case 2:
            status = "Done";
            break;
        case 3:
            status = "Doing";
            break;
        default:
            status = "Unknown";
            break;
    }
    obj.addTask(developer, taskName, taskID, duration, status);
}

    public int getNumTasks() {
        return numTasks;
    }

    
      
    
}//end of class
