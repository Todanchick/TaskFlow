import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        Task[] tasks = new Task[10];
        int taskCount = 0;
        while (running) {
            System.out.println("\n1. Add task");
            System.out.println("2. Show all tasks");
            System.out.println("3. Exit");

            String choice = scanner.nextLine();

            if(choice.equals("1")) {
                System.out.println("Pls enter task name: ");
                String taskName = scanner.nextLine();
                System.out.println("Pls enter task description: ");
                String taskDescription = scanner.nextLine();

                Task task = new Task();
                task.id = taskCount + 1;
                task.title = taskName;
                task.description = taskDescription;
                task.status = "NEW";

                tasks[taskCount] = task;
                taskCount++;

                System.out.println("Task created: " + task.title);
            } else if(choice.equals("2")) {
                for(int i = 0; i < taskCount; i++) {
                    System.out.print(tasks[i].id + ". ");
                    System.out.print(tasks[i].title);
                    System.out.println(" [" + tasks[i].status + "]");
                }

            } else if(choice.equals("3")) {
                running = false;
            }
        }
        System.out.println("Program finished");
    }
}
