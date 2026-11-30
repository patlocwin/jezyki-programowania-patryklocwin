package lab02.zadanie4;

public class BmiCalculator {
    public double calculate(double weightKg, double heightCm) {
        double heightMeters = heightCm / 100.0;
        return weightKg / (heightMeters * heightMeters);
    }

    public String getCategory(double bmi) {
        if (bmi < 18.5) {
            return "Niedowaga";
        }
        if (bmi < 25.0) {
            return "Prawidłowa waga";
        }
        if (bmi < 30.0) {
            return "Nadwaga";
        }
        return "Otyłość";
    }
}
