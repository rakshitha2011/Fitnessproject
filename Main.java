import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        User user = new User();

        System.out.print("Enter User ID: ");
        user.setUserid(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Name: ");
        user.setName(sc.nextLine());

        System.out.print("Enter Age: ");
        user.setAge(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Gender: ");
        user.setGender(sc.nextLine());

        System.out.print("Enter Height (m): ");
        user.setHeight(sc.nextDouble());

        System.out.print("Enter Weight (kg): ");
        user.setWeight(sc.nextDouble());

        // BMI Calculation
        double bmi =
                BMIService.calculateBMI(
                        user.getHeight(),
                        user.getWeight()
                );

        user.setBmi(bmi);

        // BMI Status
        user.setStatus(
                BMIService.getStatus(bmi)
        );

        // Insert into Database
        UserDAO dao = new UserDAO();

        dao.insertUser(user);

        // Display Output
        System.out.println("\n===== FITNESS REPORT =====");

        System.out.println(
                "User ID : " + user.getUserid()
        );

        System.out.println(
                "Name    : " + user.getName()
        );

        System.out.println(
                "Age     : " + user.getAge()
        );

        System.out.println(
                "Gender  : " + user.getGender()
        );

        System.out.println(
                "Height  : " + user.getHeight()
        );

        System.out.println(
                "Weight  : " + user.getWeight()
        );

        System.out.printf(
                "BMI     : %.2f\n",
                user.getBmi()
        );

        System.out.println(
                "Status  : " + user.getStatus()
        );

        sc.close();
    }
}