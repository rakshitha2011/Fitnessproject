public class BMIService {

    public static double calculateBMI(
            double height,
            double weight
    ) {

        return weight / (height * height);
    }

    public static String getStatus(double bmi) {

        if (bmi < 18.5) {

            return "Underweight";

        }
        else if (bmi >= 18.5 && bmi < 24.9) {

            return "Normal Weight";

        }
        else if (bmi >= 25 && bmi < 29.9) {

            return "Overweight";

        }
        else {

            return "Obese";
        }
    }
}