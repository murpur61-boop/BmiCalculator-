public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();
        double height = 1.65;
        double weight = 55;
        int bmi = service.calculate(height, weight);
        System.out.println("BMI: " + bmi);
    }
}