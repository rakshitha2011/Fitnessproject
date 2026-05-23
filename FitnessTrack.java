import java.util.Scanner;

class Workout {
    int id;
    String name;
    boolean completed;

    Workout(int id, String name) {
        this.id = id;
        this.name = name;
        this.completed = false;
    }
}

class FitnessController {

    Workout[] workouts;
    int count;

    FitnessController(int size) {
        workouts = new Workout[size];
        count = 0;
    }

    void addWorkout(int id, String name) {
        workouts[count++] = new Workout(id, name);
    }

    Workout[] getWorkouts() {
        return workouts;
    }

    int getCount() {
        return count;
    }

    Workout findWorkout(String name) {
        for (int i = 0; i < count; i++) {
            if (workouts[i].name.equalsIgnoreCase(name)) {
                return workouts[i];
            }
        }
        return null;
    }

    String completeWorkout(String name) {
        Workout w = findWorkout(name);
        if (w == null) return "Workout Not Found";

        if (!w.completed) {
            w.completed = true;
            return "Workout Completed Successfully";
        }
        return "Workout Already Completed";
    }

    String resetWorkout(String name) {
        Workout w = findWorkout(name);
        if (w == null) return "Workout Not Found";

        if (w.completed) {
            w.completed = false;
            return "Workout Reset Successfully";
        }
        return "Workout was not completed";
    }
}

class FitnessView {

    Scanner sc = new Scanner(System.in);

    void showMenu() {
        System.out.println("\n--- Fitness Tracker Menu ---");
        System.out.println("1. Display Workouts");
        System.out.println("2. Search Workout");
        System.out.println("3. Complete Workout");
        System.out.println("4. Reset Workout");
        System.out.println("5. Exit");
    }

    int getChoice() {
        System.out.print("Enter choice: ");
        return sc.nextInt();
    }

    String getName(String msg) {
        sc.nextLine();
        System.out.print(msg);
        return sc.nextLine();
    }

    void displayWorkouts(Workout[] workouts, int count) {
        System.out.println("\nWorkouts:");
        for (int i = 0; i < count; i++) {
            System.out.println(workouts[i].id + " - " + workouts[i].name +
                    " - " + (workouts[i].completed ? "Completed" : "Pending"));
        }
    }

    void showMessage(String msg) {
        System.out.println(msg);
    }
}

public class FitnessTrack {
    public static void main(String[] args) {

        FitnessController controller = new FitnessController(10);
        FitnessView view = new FitnessView();

        controller.addWorkout(1, "Push Ups");
        controller.addWorkout(2, "Squats");
        controller.addWorkout(3, "Running");

        while (true) {

            view.showMenu();
            int choice = view.getChoice();

            switch (choice) {

                case 1:
                    view.displayWorkouts(controller.getWorkouts(), controller.getCount());
                    break;

                case 2:
                    String search = view.getName("Enter workout name: ");
                    if (controller.findWorkout(search) != null)
                        view.showMessage("Workout Found");
                    else
                        view.showMessage("Workout Not Found");
                    break;

                case 3:
                    String complete = view.getName("Enter workout name: ");
                    view.showMessage(controller.completeWorkout(complete));
                    break;

                case 4:
                    String reset = view.getName("Enter workout name: ");
                    view.showMessage(controller.resetWorkout(reset));
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
