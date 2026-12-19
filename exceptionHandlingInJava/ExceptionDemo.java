public class ExceptionDemo {
    public static void main(String[] args) {
        try {
            int days = 0;
            int totalCost = 500;
            int costPerDay = totalCost / days; // Throws ArithmeticException
            System.out.println("Per day: " + costPerDay); // Skipped!
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Calculation finished.");
        }

        System.out.println("Program continues normally.");
    }
}
