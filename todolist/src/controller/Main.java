package controller;

import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/todo";
        String username = "root";
        String password = "Elang@2005";
        Connection con = (Connection) DriverManager.getConnection(url, username, password);
        int choice;
        do {
            System.out.println("************Welcome to do list************");
            System.out.println("Add new task");
            System.out.println("veiw task");
            System.out.println("Delete task");
            System.out.println("update task");
            System.out.println("exit");
            System.out.println("***********************************");
            System.out.println("enter your choice by number");
            choice = sc.nextInt();
            if (choice == 1) {
                sc.nextLine();
                System.out.println("************** Add New Task **********");
                System.out.println("Enter the task name");
                String task_name = sc.nextLine();
                System.out.println("Enter the author name:");
                String author_name = sc.nextLine();
                System.out.println("Enter the status of the task:");
                String status = sc.next();
                // query exeution
                String query = "insert into todolist(task_name,author_name,task_status)values(?,?,?)";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, task_name);
                ps.setString(2, author_name);
                ps.setString(3, status);
                ps.executeUpdate();
            } 
            else if (choice == 2) 
            {
                sc.nextLine();
                System.out.println("************view task****************");
                System.out.println("Task ID\t\t\tTask Name\ttAuthor Name\t\ttStatus");
                Statement s = con.createStatement();
                ResultSet rs = s.executeQuery("select * from todolist");
                while (rs.next()) {
                    System.out.printf("%-20d %-20s %-20s %s\n", rs.getInt("tid"), rs.getString("task_name"),
                            rs.getString("author_name"), rs.getString("task_status"));
                }
            } 
            else if (choice == 3) 
            {

            } 
            else if (choice == 4)
             {
                System.out.println("*************** update task ******************");
                System.out.println("Enter teh Id to update");
                int id = sc.nextInt();
                System.out.println("Enter the updated status");
                String status = sc.next();
                // query exection
                String query = "update todolist set task_status=? where tid=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, status);
                ps.setInt(2, id);
                ps.executeUpdate();
                System.out.println("Task updated successfully!!!");
            }
        } while (choice != 5);
    }
}