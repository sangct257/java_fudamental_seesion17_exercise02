package org.example;

import org.example.dao.TaskManagement;
import org.example.entity.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static Scanner scanner = new Scanner(System.in);
    public static TaskManagement taskManagement = new TaskManagement();
    public static void main(String[] args) {
        while (true){
            System.out.println("""
                    ============== Menu Quản Lý To-Do List =============
                    1. Thêm công việc
                    2. liệt kê công việc
                    3. Cập nhập trạng thái
                    4. Xoá công việc
                    5. Tìm kiếm công việc
                    6. Thống kê công việc
                    7. Thoát
                    Lựa chọn của bạn: 
                    """);
            int choice = inputInt();
            switch (choice){
                case 1:
                    insertTask();
                    break;
                case 2:
                    showTask();
                    break;
                case 3:
                    updateStatus();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    searchTaskByTaskName();
                    break;
                case 6:
                    showTaskStatistics();
                    break;
                case 7:
                    System.out.println("Thoát chương trình!");
                    System.exit(0);
                default:
                    System.out.println("Vui lòng chọn từ 1 đến 7");
            }
        }
    }

    public static int inputInt(){
        while (true){
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e){
                System.out.println("Nhập một số nguyên. Vui lòng nhập lại!");
            }
        }
    }

    public static String inputNonEmptyString(String message){
        while (true){
            System.out.print(message);
            String input = scanner.nextLine().trim();

            if (input.isEmpty()){
                System.out.println("Không được để trống!");
            } else {
               return input;
            }
        }
    }

    public static String inputStatus(){
        while (true){
            System.out.println("Chọn trạng thái (Nhập số): 1. chưa hoàn thành | 2. đã hoàn thành");
            System.out.println("Lựa chọn của bạn: ");
            int option = inputInt();
            if (option == 1){
                return "chưa hoàn thành";
            } else if (option == 2){
                return "đã hoàn thành";
            } else {
                System.out.println("Chỉ được chọn 1 trong 2");
            }
        }
    }
    public static void insertTask(){
        String taskName = inputNonEmptyString("Mời nhập tên công việc: ");
        String status = inputStatus();

        if (taskManagement.addTask(taskName,status)){
            System.out.println("Thêm mới thành công!");
        } else {
            System.out.println("Thêm mới thất bại!");
        }
    }

    public static void showTask(){
        List<Task> list = taskManagement.listTasks();
        if (list.isEmpty()){
            System.out.println("Chưa có công việc nào!");
        }
        list.stream().forEach(System.out::println);
    }

    public static void updateStatus(){
        System.out.print("Nhập id công việc cần sửa: ");
        int id = inputInt();
        String status = inputStatus();
        if (taskManagement.updateTaskStatus(id,status)){
            System.out.println("Cập nhập thành công!");
        } else {
            System.out.println("Cập nhập thất bại!");
        }
    }

    public static void deleteTask(){
        System.out.print("Nhập id công việc cần xoá: ");
        int id = inputInt();
        if (taskManagement.deleteTask(id)){
            System.out.println("Xoá thành công!");
        } else {
            System.out.println("Xoá thất bại!");
        }
    }

    public static void searchTaskByTaskName(){
        String taskName = inputNonEmptyString("Mời nhập tên công việc cần tìm: ");
        List<Task> list = taskManagement.searchTaskByName(taskName);
        list.stream().forEach(System.out::println);
    }

    public static void showTaskStatistics(){
        Map<String,Integer> map = taskManagement.taskStatistics();
        if (map.isEmpty()){
            System.out.println("Chưa có thông tin nào của công việc!");
        }

        int total = 0;
        for (Map.Entry<String,Integer> entry : map.entrySet()){
            System.out.println("Trạng thái: "+entry.getKey() + ", Số lượng: "+entry.getValue());
            total += + entry.getValue();
        }
    }
}