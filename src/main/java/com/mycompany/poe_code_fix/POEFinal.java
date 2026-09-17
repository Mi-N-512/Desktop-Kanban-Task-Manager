/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poe_code_fix;

import java.util.Arrays;
import javax.swing.*;

/**
 *
 * @author Contributor
 */
public class POEFinal {

    //instanace 
    public static Task obc = new Task();

    //Arrays
    public static String[] developers = new String[0];
    public static String[] taskNames = new String[0];
    public static int[] taskIDs = new int[0];
    public static int[] taskDuration = new int[0];
    public static String[] taskStatus = new String[0];

    // Method to add a task to the arrays
    public static void addTask(String developer, String taskName, int taskID, int duration, String status) {
    developers = Arrays.copyOf(developers, developers.length + 1);
    developers[developers.length - 1] = developer;

    taskNames = Arrays.copyOf(taskNames, taskNames.length + 1);
    taskNames[taskNames.length - 1] = taskName;

    taskIDs = Arrays.copyOf(taskIDs, taskIDs.length + 1);
    taskIDs[taskIDs.length - 1] = taskID;

    taskDuration = Arrays.copyOf(taskDuration, taskDuration.length + 1);
    taskDuration[taskDuration.length - 1] = duration;

    taskStatus = Arrays.copyOf(taskStatus, taskStatus.length + 1);
    taskStatus[taskStatus.length - 1] = status;
}


    // Method to display tasks with status 'done'
    public static void tasks_Status_Done() {
        //loops until taskstatus is complete
        for (int i = 0; i < taskStatus.length; i++) {
            //only tasks that is complete it will loop and display
            if (taskStatus[i].equalsIgnoreCase("done")) {
                JOptionPane.showMessageDialog(null,"Tasks with status 'done':\n" + "Developer: " + developers[i] + ", Task Name: " + taskNames[i] + ", Duration: " + taskDuration[i]);
            }
        }
    } // End of displayTasksWithStatusDone method

    // Method to display developer and duration of the task with the longest duration
    public static void disp_Long_Duration() {
        int maxDuration = 0;
        int maxIndex = -1;

        for (int i = 0; i < taskDuration.length; i++) {
            if (taskDuration[i] > maxDuration) {
                maxDuration = taskDuration[i];
                maxIndex = i;
            }
        }

        if (maxIndex != -1) {
            JOptionPane.showMessageDialog(null,"Developer with longest duration: " + developers[maxIndex] + "Duration: " + taskDuration[maxIndex] + " hours");
        } else {
            JOptionPane.showMessageDialog(null,"No tasks were created");
        }
    } // End of displayClassWithLongestDuration method

    // Method to search for a task by name and display task details
    public static void searchTask_Name() {
        String taskName = JOptionPane.showInputDialog("Enter task name:");
        //flag set to false 
        boolean found = false;

        for (int i = 0; i < taskNames.length; i++) {
            if (taskNames[i].equalsIgnoreCase(taskName)) {
                JOptionPane.showMessageDialog(null,"Task Name: " + taskNames[i] + ", Developer: " + developers[i] + ", Status: " + taskStatus[i]);
                found = true;
            }
        }
//if the name of the task does not exist it will not be found
        if (!found) {
            JOptionPane.showMessageDialog(null,"Task not found.");
        }
    } // End of searchTaskByName method

    // Method to search for tasks assigned to a developer and display task details
    public static void search_Tasks_Dev() {
        String developer = JOptionPane.showInputDialog("Enter developer's full name:");
        boolean found = false;

        for (int i = 0; i < developers.length; i++) {
            if (developers[i].equalsIgnoreCase(developer)) {
                JOptionPane.showMessageDialog(null,"Task Name: " + taskNames[i] + ", Status: " + taskStatus[i]);
                found = true;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(null,"No tasks assigned to this developer.");
        }
    } // End of searchTasksByDeveloper method

    // Method to delete a task by name
    public static void delete_Task_Name() {
        String taskName = JOptionPane.showInputDialog("Enter task name:");
        for (int i = 0; i < taskNames.length; i++) {
            if (taskNames[i].equalsIgnoreCase(taskName)) {
                // Shift the elements to remove the task
                for (int j = i; j < taskNames.length - 1; j++) {
                    developers[j] = developers[j + 1];
                    taskNames[j] = taskNames[j + 1];
                    taskIDs[j] = taskIDs[j + 1];
                    taskDuration[j] = taskDuration[j + 1];
                    taskStatus[j] = taskStatus[j + 1];
                }

                // Resize the arrays
                developers = Arrays.copyOf(developers, developers.length - 1);
                taskNames = Arrays.copyOf(taskNames, taskNames.length - 1);
                taskIDs = Arrays.copyOf(taskIDs, taskIDs.length - 1);
                taskDuration = Arrays.copyOf(taskDuration, taskDuration.length - 1);
                taskStatus = Arrays.copyOf(taskStatus, taskStatus.length - 1);

                JOptionPane.showMessageDialog(null,"Task deleted successfully.");
                return;
            }
        }

        JOptionPane.showMessageDialog(null,"Task was not found.");
    } // End of deleteTaskByName method

    // Method to display a report with all task details
    public static void fullTaskReport() {
        for (int i = 0; i < taskNames.length; i++) {
            JOptionPane.showMessageDialog(null,"Task Report:\n" + "Task Name: " + taskNames[i] + ", Developer: " + developers[i] + ", Task ID: " + taskIDs[i] + ", Duration: " + taskDuration[i] + ", Status: " + taskStatus[i]);
        }
    } // End of displayFullTaskReport method

    // Method to display the kanban options menu
    public static void kanbanOptionsMenu() {
        String menu = "Menu:\n"
                + "1. Display tasks with status 'done'\n"
                + "2. Display class with longest duration\n"
                + "3. Search task by name\n"
                + "4. Search tasks by developer\n"
                + "5. Delete task by name\n"
                + "6. Display full task report\n"
                + "7. Exit";

        int choice;
        do {
            choice = Integer.parseInt(JOptionPane.showInputDialog(menu));
            switch (choice) {
                case 1:
                    tasks_Status_Done();
                    break;
                case 2:
                    disp_Long_Duration();
                    break;
                case 3:
                    searchTask_Name();
                    break;
                case 4:
                    search_Tasks_Dev();
                    break;
                case 5:
                    delete_Task_Name();
                    break;
                case 6:
                    fullTaskReport();
                    break;
                case 7:
                    JOptionPane.showMessageDialog(null, "Exiting the program...");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid choice!");
                    break;
            }
        } while (choice != 7);
    }//end of method

}//end of class
