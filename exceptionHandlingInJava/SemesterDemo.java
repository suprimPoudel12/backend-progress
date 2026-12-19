import java.util.Scanner;

public class SemesterDemo {
    static void validateSemester(int sem) throws InvalidSemException {
        if (sem < 1 || sem > 8) {
            throw new InvalidSemException("Invalid semester: " + sem + ". Must be between 1 and 8.");
        }
        System.out.println("Semester " + sem + " is valid.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter your semester (1-8): ");
            int sem = sc.nextInt();
            validateSemester(sem);
        } catch (InvalidSemException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
